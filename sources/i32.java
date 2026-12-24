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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i32 implements sxa, txa, kz4, ky4, vd, wpc, v93, bqc, dt2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ i32(byte b) {
        this.a = b;
    }

    public static nm2 a() {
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
                        return new nm2(new PrismaHighlighter(byteArray));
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

    @Override // txa
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((j32) obj).setLoadProgress(f);
                break;
            case 3:
                ((o32) obj).setSwipeOffsetY(f);
                break;
            case 18:
                ym2 ym2Var = (ym2) obj;
                ym2Var.N1 = f;
                if (ym2Var.getParent() != null) {
                    ((View) ym2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 20:
                ym2 ym2Var2 = (ym2) obj;
                ym2Var2.O1 = f;
                if (ym2Var2.getParent() != null) {
                    ((View) ym2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 22:
                ym2 ym2Var3 = (ym2) obj;
                ym2Var3.P1 = f;
                if (ym2Var3.getParent() != null) {
                    ((View) ym2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                ym2 ym2Var4 = (ym2) obj;
                ym2Var4.Q1 = f;
                if (ym2Var4.getParent() != null) {
                    ((View) ym2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // v93
    public final x93 createDataSource() {
        return new iy(a.b);
    }

    @Override // bqc
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // dt2
    public final List e(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // ky4
    public final boolean f(xv6 xv6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.S1.containsValue(xv6Var);
        }
    }

    @Override // sxa
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((j32) obj).c;
            case 2:
                return ((o32) obj).getSwipeOffsetY();
            case 17:
                return ((ym2) obj).N1;
            case 19:
                return ((ym2) obj).O1;
            case 21:
                return ((ym2) obj).P1;
            default:
                return ((ym2) obj).Q1;
        }
    }

    @Override // wpc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? wi6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // kz4
    public final Object k(Object obj) {
        switch (this.a) {
            case 4:
                uxa uxaVar = o32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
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
