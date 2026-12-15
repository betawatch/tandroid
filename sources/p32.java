// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.utils.code.highlight.PrismaHighlighter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p32 implements nva, ova, bz4, by4, vd, kmc, aa3, pmc, ft2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ p32(byte b) {
        this.a = b;
    }

    public static om2 a() {
        InputStream open = a.b.getAssets().open("grammars.dat");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[TLObject.FLAG_13];
                while (true) {
                    int read = open.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        open.close();
                        return new om2(new PrismaHighlighter(byteArray));
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static /* synthetic */ void c(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void g(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // ova
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((q32) obj).setLoadProgress(f);
                break;
            case 3:
                ((v32) obj).setSwipeOffsetY(f);
                break;
            case 18:
                zm2 zm2Var = (zm2) obj;
                zm2Var.N1 = f;
                if (zm2Var.getParent() != null) {
                    ((View) zm2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 20:
                zm2 zm2Var2 = (zm2) obj;
                zm2Var2.O1 = f;
                if (zm2Var2.getParent() != null) {
                    ((View) zm2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 22:
                zm2 zm2Var3 = (zm2) obj;
                zm2Var3.P1 = f;
                if (zm2Var3.getParent() != null) {
                    ((View) zm2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                zm2 zm2Var4 = (zm2) obj;
                zm2Var4.Q1 = f;
                if (zm2Var4.getParent() != null) {
                    ((View) zm2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // aa3
    public final ca3 createDataSource() {
        return new iy(a.b);
    }

    @Override // by4
    public final boolean d(qu6 qu6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.Y1.containsValue(qu6Var);
        }
    }

    @Override // ft2
    public final List e(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // kmc
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? fi6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // nva
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((q32) obj).c;
            case 2:
                return ((v32) obj).getSwipeOffsetY();
            case 17:
                return ((zm2) obj).N1;
            case 19:
                return ((zm2) obj).O1;
            case 21:
                return ((zm2) obj).P1;
            default:
                return ((zm2) obj).Q1;
        }
    }

    @Override // pmc
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // bz4
    public final Object n(Object obj) {
        switch (this.a) {
            case 4:
                pva pvaVar = v32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 6:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }
}
