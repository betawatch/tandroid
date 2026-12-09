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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t32 implements lua, mua, py4, px4, vd, alc, o93, flc, us2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ t32(byte b) {
        this.a = b;
    }

    public static cm2 a() {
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
                        return new cm2(new PrismaHighlighter(byteArray));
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

    public static /* synthetic */ void f(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // mua
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((u32) obj).setLoadProgress(f);
                break;
            case 3:
                ((z32) obj).setSwipeOffsetY(f);
                break;
            case 18:
                nm2 nm2Var = (nm2) obj;
                nm2Var.N1 = f;
                if (nm2Var.getParent() != null) {
                    ((View) nm2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 20:
                nm2 nm2Var2 = (nm2) obj;
                nm2Var2.O1 = f;
                if (nm2Var2.getParent() != null) {
                    ((View) nm2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 22:
                nm2 nm2Var3 = (nm2) obj;
                nm2Var3.P1 = f;
                if (nm2Var3.getParent() != null) {
                    ((View) nm2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                nm2 nm2Var4 = (nm2) obj;
                nm2Var4.Q1 = f;
                if (nm2Var4.getParent() != null) {
                    ((View) nm2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // o93
    public final q93 createDataSource() {
        return new iy(a.b);
    }

    @Override // px4
    public final boolean d(hu6 hu6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.L1.containsValue(hu6Var);
        }
    }

    @Override // us2
    public final List e(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // alc
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? kh6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // lua
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((u32) obj).c;
            case 2:
                return ((z32) obj).getSwipeOffsetY();
            case 17:
                return ((nm2) obj).N1;
            case 19:
                return ((nm2) obj).O1;
            case 21:
                return ((nm2) obj).P1;
            default:
                return ((nm2) obj).Q1;
        }
    }

    @Override // py4
    public final Object h(Object obj) {
        switch (this.a) {
            case 4:
                nua nuaVar = z32.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // vd
    public final void m(de deVar, int i) {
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
