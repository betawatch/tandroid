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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class gh implements we, hl6, b06, wc7, zc7, ct7, ny2 {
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

    @Override // ct7
    public final void a(String str) {
        ((a2b) this.d).L0(this.c, str, this.b);
    }

    @Override // ny2
    public final void accept(Object obj) {
        bzb bzbVar = (bzb) this.d;
        r93 r93Var = (r93) obj;
        bzbVar.h.getClass();
        byte[] u = ho2.u(r93Var.a, r93Var.c);
        ye8 ye8Var = bzbVar.c;
        ye8Var.L(u.length, u);
        bzbVar.a.e(u.length, ye8Var);
        long j = r93Var.b;
        ix4 ix4Var = bzbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            alf.q(ix4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = ix4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        bzbVar.a.a(j2, this.c | 1, u.length, 0, null);
    }

    @Override // wc7
    public final void g(px8 px8Var, ha7 ha7Var) {
        cd7 cd7Var = (cd7) this.d;
        px8Var.p(cd7Var.f(ha7Var, px8Var, this.c), this.b);
    }

    @Override // hl6
    public final void invoke(Object obj) {
        ((ql) obj).k((pl) this.d, this.c, this.b);
    }

    @Override // zc7
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
        long j;
        try {
            b16 a = f61.a((IBinder) this.d);
            z06 p = b16.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(s67.a(ha7Var.c, bundle));
            }
            zq9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                ib7Var.t();
                i3 = ib7Var.t.l0();
                ib7Var.t();
                j = ib7Var.t.k();
            } else {
                j = this.b;
            }
            return ib7Var.o(ha7Var, g, i3, j);
        } catch (RuntimeException e) {
            j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return ybf.b(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // b06
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        kyc kycVar = (kyc) this.d;
        int i = this.c;
        long j = this.b;
        zz5 o = imageReceiver.o();
        zz5 t = imageReceiver.t();
        if (!z || o == null) {
            return;
        }
        if (t != null) {
            Drawable drawable = t.d;
            if (drawable instanceof gjd) {
                list = ((gjd) drawable).a;
                bitmap = o.c;
                if (bitmap == null) {
                    Drawable drawable2 = o.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                kycVar.a(new xid(bitmap, 0, list));
                oj2.e(i);
                oj2.s.b(new kj2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = o.c;
        if (bitmap == null) {
        }
        kycVar.a(new xid(bitmap, 0, list));
        oj2.e(i);
        oj2.s.b(new kj2(j, bitmap, (byte) 0));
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
                    TLRPC.UserFull b22 = pq7.v1(i2).b2(hwc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (b22 != null) {
                        String str = b22.about;
                        if ((str != null ? str : "").equals(trim)) {
                            cn.x1(editText);
                            efVar.dismiss();
                            break;
                        } else {
                            b22.about = trim;
                            j38.f(i2).k(70, Long.valueOf(j), b22);
                        }
                    }
                    TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                    tLMethod_account_updateProfile.about = trim;
                    j38.e().k(j38.Y4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateProfile, new lj2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull O0 = pq7.v1(i2).O0(j2);
                    String obj2 = editText.getText().toString();
                    if (O0 != null) {
                        String str2 = O0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            cn.x1(editText);
                            efVar.dismiss();
                            break;
                        } else {
                            O0.about = obj2;
                            j38 f = j38.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, O0, 0, bool, bool);
                        }
                    }
                    j38.e().k(j38.Y4, 2, Long.valueOf(j));
                    pq7 v1 = pq7.v1(i2);
                    TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
                    tLMethod_messages_editChatAbout.peer = v1.m1(-j2);
                    tLMethod_messages_editChatAbout.about = obj2;
                    v1.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new zi5(v1, O0, obj2, (byte) 23), 64);
                }
                efVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = pq7.v1(hwc.w0).c4.edit();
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

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }
}
