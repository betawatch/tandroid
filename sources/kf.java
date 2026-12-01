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
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf implements ed, fb6, oq5, q27, t27, ti7, ru2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kf(tj tjVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = tjVar;
        this.c = i;
        this.b = j;
    }

    @Override // ti7
    public final void a(String str) {
        ((eoa) this.d).F0(this.c, str, this.b);
    }

    @Override // ru2
    public final void accept(Object obj) {
        vjb vjbVar = (vjb) this.d;
        v53 v53Var = (v53) obj;
        vjbVar.h.getClass();
        byte[] l3 = qcf.l3(v53Var.a, v53Var.c);
        m28 m28Var = vjbVar.c;
        m28Var.L(l3.length, l3);
        vjbVar.a.e(l3.length, m28Var);
        long j = v53Var.b;
        kq4 kq4Var = vjbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            x1f.p(kq4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = kq4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        vjbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // oq5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        shc shcVar = (shc) this.d;
        int i = this.c;
        long j = this.b;
        mq5 p = imageReceiver.p();
        mq5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof x0d) {
                list = ((x0d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                shcVar.a(new q0d(bitmap, 0, list));
                dg2.e(i);
                dg2.s.c(new zf2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        shcVar.a(new q0d(bitmap, 0, list));
        dg2.e(i);
        dg2.s.c(new zf2(j, bitmap, (byte) 0));
    }

    @Override // q27
    public final void f(cl8 cl8Var, b07 b07Var) {
        w27 w27Var = (w27) this.d;
        cl8Var.p(w27Var.f(b07Var, cl8Var, this.c), this.b);
    }

    @Override // fb6
    public final void invoke(Object obj) {
        ((uj) obj).n((tj) this.d, this.c, this.b);
    }

    @Override // t27
    public final Object n(c17 c17Var, b07 b07Var, int i) {
        long j;
        try {
            pr5 a = r31.a((IBinder) this.d);
            mr5 p = pr5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(jw6.a(b07Var.c, bundle));
            }
            ce9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                c17Var.t();
                i3 = c17Var.t.l0();
                c17Var.t();
                j = c17Var.t.k();
            } else {
                j = this.b;
            }
            return c17Var.o(b07Var, f, i3, j);
        } catch (RuntimeException e) {
            ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return ete.b(e);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = fg7.s1(i2).Y1(bgc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            gl.u1(editText);
                            hdVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            nr7.f(i2).k(68, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    nr7.e().k(nr7.S4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ag2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = fg7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            gl.u1(editText);
                            hdVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            nr7 f = nr7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(31, N0, 0, bool, bool);
                        }
                    }
                    nr7.e().k(nr7.S4, 2, Long.valueOf(j));
                    fg7 s1 = fg7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new l95(s1, N0, obj2, (byte) 20), 64);
                }
                hdVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = fg7.s1(bgc.t0).X3.edit();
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

    public /* synthetic */ kf(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ kf(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ kf(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
    }
}
