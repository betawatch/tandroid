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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf implements ed, fb6, nq5, p27, s27, ti7, ru2 {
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
        ((foa) this.d).F0(this.c, str, this.b);
    }

    @Override // ru2
    public final void accept(Object obj) {
        wjb wjbVar = (wjb) this.d;
        v53 v53Var = (v53) obj;
        wjbVar.h.getClass();
        byte[] l3 = rcf.l3(v53Var.a, v53Var.c);
        n28 n28Var = wjbVar.c;
        n28Var.L(l3.length, l3);
        wjbVar.a.e(l3.length, n28Var);
        long j = v53Var.b;
        jq4 jq4Var = wjbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            y1f.p(jq4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = jq4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        wjbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // nq5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        vhc vhcVar = (vhc) this.d;
        int i = this.c;
        long j = this.b;
        lq5 p = imageReceiver.p();
        lq5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof y0d) {
                list = ((y0d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                vhcVar.a(new r0d(bitmap, 0, list));
                dg2.e(i);
                dg2.s.c(new zf2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        vhcVar.a(new r0d(bitmap, 0, list));
        dg2.e(i);
        dg2.s.c(new zf2(j, bitmap, (byte) 0));
    }

    @Override // p27
    public final void e(el8 el8Var, a07 a07Var) {
        v27 v27Var = (v27) this.d;
        el8Var.p(v27Var.f(a07Var, el8Var, this.c), this.b);
    }

    @Override // fb6
    public final void invoke(Object obj) {
        ((uj) obj).n((tj) this.d, this.c, this.b);
    }

    @Override // s27
    public final Object m(b17 b17Var, a07 a07Var, int i) {
        long j;
        try {
            or5 a = r31.a((IBinder) this.d);
            lr5 p = or5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(iw6.a(a07Var.c, bundle));
            }
            de9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                b17Var.t();
                i3 = b17Var.t.l0();
                b17Var.t();
                j = b17Var.t.k();
            } else {
                j = this.b;
            }
            return b17Var.o(a07Var, f, i3, j);
        } catch (RuntimeException e) {
            bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return fte.b(e);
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
                    TLRPC.UserFull Y1 = fg7.s1(i2).Y1(dgc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            gl.u1(editText);
                            hdVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            or7.f(i2).k(68, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    or7.e().k(or7.S4, 2, Long.valueOf(j));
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
                            or7 f = or7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(31, N0, 0, bool, bool);
                        }
                    }
                    or7.e().k(or7.S4, 2, Long.valueOf(j));
                    fg7 s1 = fg7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new k95(s1, N0, obj2, (byte) 20), 64);
                }
                hdVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = fg7.s1(dgc.t0).X3.edit();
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

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }
}
