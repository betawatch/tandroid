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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf implements ed, e96, no5, q07, t07, pg7, xt2 {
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

    @Override // pg7
    public final void a(String str) {
        ((sla) this.d).F0(this.c, str, this.b);
    }

    @Override // xt2
    public final void accept(Object obj) {
        jhb jhbVar = (jhb) this.d;
        y43 y43Var = (y43) obj;
        jhbVar.h.getClass();
        byte[] l3 = w9f.l3(y43Var.a, y43Var.c);
        b08 b08Var = jhbVar.c;
        b08Var.L(l3.length, l3);
        jhbVar.a.e(l3.length, b08Var);
        long j = y43Var.b;
        ip4 ip4Var = jhbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            yye.p(ip4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = ip4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        jhbVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override // q07
    public final void d(qi8 qi8Var, by6 by6Var) {
        w07 w07Var = (w07) this.d;
        qi8Var.p(w07Var.f(by6Var, qi8Var, this.c), this.b);
    }

    @Override // e96
    public final void invoke(Object obj) {
        ((uj) obj).n((tj) this.d, this.c, this.b);
    }

    @Override // t07
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        long j;
        try {
            op5 a = g31.a((IBinder) this.d);
            lp5 p = op5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(ju6.a(by6Var.c, bundle));
            }
            rb9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                cz6Var.t();
                i3 = cz6Var.t.l0();
                cz6Var.t();
                j = cz6Var.t.k();
            } else {
                j = this.b;
            }
            return cz6Var.o(by6Var, f, i3, j);
        } catch (RuntimeException e) {
            bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return cqe.b(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // no5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        gfc gfcVar = (gfc) this.d;
        int i = this.c;
        long j = this.b;
        lo5 p = imageReceiver.p();
        lo5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof cyc) {
                list = ((cyc) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                gfcVar.a(new vxc(bitmap, 0, list));
                jf2.e(i);
                jf2.s.c(new ff2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        gfcVar.a(new vxc(bitmap, 0, list));
        jf2.e(i);
        jf2.s.c(new ff2(j, bitmap, (byte) 0));
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = ce7.s1(i2).Y1(pdc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            gl.u1(editText);
                            hdVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            ep7.f(i2).k(68, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    ep7.e().k(ep7.S4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new gf2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = ce7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            gl.u1(editText);
                            hdVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            ep7 f = ep7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(31, N0, 0, bool, bool);
                        }
                    }
                    ep7.e().k(ep7.S4, 2, Long.valueOf(j));
                    ce7 s1 = ce7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new j75(s1, N0, obj2, (byte) 20), 64);
                }
                hdVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = ce7.s1(pdc.t0).X3.edit();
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

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
    }
}
