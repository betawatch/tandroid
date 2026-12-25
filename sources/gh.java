// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateProfile;
import org.telegram.tlgen.TLMethod_messages_editChatAbout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class gh implements we, fl6, xz5, hc7, kc7, os7, ly2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gh(pl plVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = plVar;
        this.c = i;
        this.b = j;
    }

    @Override // os7
    public final void a(String str) {
        ((a1b) this.d).L0(this.c, str, this.b);
    }

    @Override // ly2
    public final void accept(Object obj) {
        vxb vxbVar = (vxb) this.d;
        p93 p93Var = (p93) obj;
        vxbVar.h.getClass();
        byte[] u = fo2.u(p93Var.a, p93Var.c);
        yd8 yd8Var = vxbVar.c;
        yd8Var.L(u.length, u);
        vxbVar.a.e(u.length, yd8Var);
        long j = p93Var.b;
        gx4 gx4Var = vxbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            tjf.q(gx4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = gx4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        vxbVar.a.a(j2, this.c | 1, u.length, 0, null);
    }

    @Override // hc7
    public final void f(pw8 pw8Var, s97 s97Var) {
        nc7 nc7Var = (nc7) this.d;
        pw8Var.p(nc7Var.f(s97Var, pw8Var, this.c), this.b);
    }

    @Override // fl6
    public final void invoke(Object obj) {
        ((ql) obj).k((pl) this.d, this.c, this.b);
    }

    @Override // kc7
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        long j;
        try {
            x06 a = d61.a((IBinder) this.d);
            v06 p = x06.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(d67.a(s97Var.c, bundle));
            }
            zp9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                ta7Var.t();
                i3 = ta7Var.t.l0();
                ta7Var.t();
                j = ta7Var.t.k();
            } else {
                j = this.b;
            }
            return ta7Var.o(s97Var, g, i3, j);
        } catch (RuntimeException e) {
            b2e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return vaf.b(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // xz5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        cxc cxcVar = (cxc) this.d;
        int i = this.c;
        long j = this.b;
        vz5 o = imageReceiver.o();
        vz5 t = imageReceiver.t();
        if (!z || o == null) {
            return;
        }
        if (t != null) {
            Drawable drawable = t.d;
            if (drawable instanceof whd) {
                list = ((whd) drawable).a;
                bitmap = o.c;
                if (bitmap == null) {
                    Drawable drawable2 = o.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                cxcVar.a(new ohd(bitmap, 0, list));
                mj2.e(i);
                mj2.s.b(new ij2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = o.c;
        if (bitmap == null) {
        }
        cxcVar.a(new ohd(bitmap, 0, list));
        mj2.e(i);
        mj2.s.b(new ij2(j, bitmap, (byte) 0));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull c2 = cq7.w1(i2).c2(yuc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str = c2.about;
                        if ((str != null ? str : "").equals(trim)) {
                            cn.x1(editText);
                            efVar.dismiss();
                            break;
                        } else {
                            c2.about = trim;
                            v28.f(i2).k(70, Long.valueOf(j), c2);
                        }
                    }
                    TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                    tLMethod_account_updateProfile.about = trim;
                    v28.e().k(v28.Y4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateProfile, new jj2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull P0 = cq7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str2 = P0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            cn.x1(editText);
                            efVar.dismiss();
                            break;
                        } else {
                            P0.about = obj2;
                            v28 f = v28.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, P0, 0, bool, bool);
                        }
                    }
                    v28.e().k(v28.Y4, 2, Long.valueOf(j));
                    cq7 w1 = cq7.w1(i2);
                    TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
                    tLMethod_messages_editChatAbout.peer = w1.n1(-j2);
                    tLMethod_messages_editChatAbout.about = obj2;
                    w1.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new vi5(w1, P0, obj2, (byte) 20), 64);
                }
                efVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = cq7.w1(yuc.w0).c4.edit();
                if (j != 0) {
                    edit.putInt("color_" + j, 0);
                } else if (i2 == 1) {
                    edit.putInt("MessagesLed", 0);
                } else if (i2 == 0) {
                    edit.putInt("GroupLed", 0);
                } else if (i2 == 3) {
                    edit.putInt("StoriesLed", 0);
                } else if (i2 == 5 || i2 == 4) {
                    edit.putInt("ReactionsLed", 0);
                } else {
                    edit.putInt("ChannelLed", 0);
                }
                edit.commit();
                runnable.run();
                break;
        }
    }

    public /* synthetic */ gh(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ gh(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ gh(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
    }
}
