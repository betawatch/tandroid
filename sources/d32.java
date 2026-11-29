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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements toa, uoa, fw4, fv4, fe, lfc, n83, qfc, as2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ d32(byte b) {
        this.a = b;
    }

    public static kl2 c() {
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
                        return new kl2(new PrismaHighlighter(byteArray));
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

    public static /* synthetic */ void e(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void g(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // fv4
    public final boolean a(lq6 lq6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.z1.containsValue(lq6Var);
        }
    }

    @Override // uoa
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((e32) obj).setLoadProgress(f);
                break;
            case 3:
                ((j32) obj).setSwipeOffsetY(f);
                break;
            case 18:
                vl2 vl2Var = (vl2) obj;
                vl2Var.N1 = f;
                if (vl2Var.getParent() != null) {
                    ((View) vl2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 20:
                vl2 vl2Var2 = (vl2) obj;
                vl2Var2.O1 = f;
                if (vl2Var2.getParent() != null) {
                    ((View) vl2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 22:
                vl2 vl2Var3 = (vl2) obj;
                vl2Var3.P1 = f;
                if (vl2Var3.getParent() != null) {
                    ((View) vl2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                vl2 vl2Var4 = (vl2) obj;
                vl2Var4.Q1 = f;
                if (vl2Var4.getParent() != null) {
                    ((View) vl2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // n83
    public final p83 createDataSource() {
        return new ly(a.b);
    }

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // as2
    public final List f(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // toa
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((e32) obj).c;
            case 2:
                return ((j32) obj).getSwipeOffsetY();
            case 17:
                return ((vl2) obj).N1;
            case 19:
                return ((vl2) obj).O1;
            case 21:
                return ((vl2) obj).P1;
            default:
                return ((vl2) obj).Q1;
        }
    }

    @Override // lfc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? nd6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // fw4
    public final Object j(Object obj) {
        switch (this.a) {
            case 4:
                voa voaVar = j32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 6:
                ieVar.dismiss();
                break;
            default:
                ieVar.dismiss();
                break;
        }
    }
}
