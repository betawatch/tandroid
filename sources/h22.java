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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h22 implements spa, tpa, fw4, fv4, fd, hgc, r73, mgc, er2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ h22(byte b) {
        this.a = b;
    }

    public static nk2 a() {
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
                        return new nk2(new PrismaHighlighter(byteArray));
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

    public static /* synthetic */ void b(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // fv4
    public final boolean c(uq6 uq6Var) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.z1.containsValue(uq6Var);
        }
    }

    @Override // r73
    public final t73 createDataSource() {
        return new kx(a.b);
    }

    @Override // tpa
    public final void d(Object obj, float f) {
        switch (this.a) {
            case 1:
                ((i22) obj).setLoadProgress(f);
                break;
            case 3:
                ((n22) obj).setSwipeOffsetY(f);
                break;
            case 18:
                yk2 yk2Var = (yk2) obj;
                yk2Var.N1 = f;
                if (yk2Var.getParent() != null) {
                    ((View) yk2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 20:
                yk2 yk2Var2 = (yk2) obj;
                yk2Var2.O1 = f;
                if (yk2Var2.getParent() != null) {
                    ((View) yk2Var2.getParent()).invalidate();
                    break;
                }
                break;
            case 22:
                yk2 yk2Var3 = (yk2) obj;
                yk2Var3.P1 = f;
                if (yk2Var3.getParent() != null) {
                    ((View) yk2Var3.getParent()).invalidate();
                    break;
                }
                break;
            default:
                yk2 yk2Var4 = (yk2) obj;
                yk2Var4.Q1 = f;
                if (yk2Var4.getParent() != null) {
                    ((View) yk2Var4.getParent()).invalidate();
                    break;
                }
                break;
        }
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // er2
    public final List f(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // hgc
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        return num.intValue() == 0 ? xd6.H(',', "Stars", num2.intValue()) : String.valueOf(num2);
    }

    @Override // spa
    public final float get(Object obj) {
        switch (this.a) {
            case 0:
                return ((i22) obj).c;
            case 2:
                return ((n22) obj).getSwipeOffsetY();
            case 17:
                return ((yk2) obj).N1;
            case 19:
                return ((yk2) obj).O1;
            case 21:
                return ((yk2) obj).P1;
            default:
                return ((yk2) obj).Q1;
        }
    }

    @Override // fw4
    public final Object k(Object obj) {
        switch (this.a) {
            case 4:
                upa upaVar = n22.c0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.I;
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 6:
                idVar.dismiss();
                break;
            default:
                idVar.dismiss();
                break;
        }
    }
}
