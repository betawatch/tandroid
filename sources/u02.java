// default package

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u02 implements gj, ed, fn3, nq5, wf6, s27, vw9, ti7, lf5, mi7, l83 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u02(long j, db0 db0Var) {
        this.a = (byte) 10;
        this.b = j;
        this.c = db0Var;
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // ti7
    public final void a(String str) {
        ueb uebVar = (ueb) this.c;
        fg7.s1(uebVar.a0.a).O1().q(this.b, str, new leb(uebVar, (byte) 2));
    }

    @Override // vw9
    public final Object apply(Object obj) {
        db0 db0Var = (db0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = db0Var.a;
        hr8 hr8Var = db0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(ir8.a(hr8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(ir8.a(hr8Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // wf6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 6:
                float[] fArr = FragmentContextView.W0;
                oca.B(((ng6) obj).h.K1).q0(mca.d(messageMedia, this.b, null, null, null, null, true, 0));
                break;
            default:
                String str = LaunchActivity.C1;
                oca.B(((int[]) obj)[0]).q0(mca.d(messageMedia, this.b, null, null, null, null, true, 0));
                break;
        }
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                t01 t01Var = (t01) this.c;
                long j = this.b;
                lq5 p = imageReceiver.p();
                if (z && p != null) {
                    Bitmap bitmap = p.c;
                    if (bitmap == null) {
                        Drawable drawable = p.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    t01Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    break;
                }
                break;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                lq5 p2 = imageReceiver.p();
                if (z && p2 != null && !p2.c.isRecycled()) {
                    Bitmap bitmap2 = p2.c;
                    if (bitmap2 == null) {
                        Drawable drawable2 = p2.d;
                        if (drawable2 instanceof BitmapDrawable) {
                            bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                        }
                    }
                    if (bitmap2 == null) {
                        if (resultCallback != null) {
                            resultCallback.onComplete(null);
                            break;
                        }
                    } else {
                        if (resultCallback != null) {
                            resultCallback.onComplete(new Pair(Long.valueOf(j2), bitmap2));
                        }
                        Utilities.e.c(new zf2(j2, bitmap2, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    @Override // fn3
    public final void c(TLRPC.TL_error tL_error, String str) {
        vhc vhcVar = (vhc) this.c;
        if (str == null) {
            ho3.K(tL_error);
        }
        gl.e3(new do3(vhcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override // l83
    public final n83 createDataSource() {
        return new nkc(((rkc) this.c).h.createDataSource(), this.b);
    }

    @Override // lf5
    public final void g(int i, ArrayList arrayList) {
        j4c j4cVar = (j4c) this.c;
        e eVar = j4cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            TLRPC.User user = (TLRPC.User) arrayList.get(i2);
            fg7 messagesController = eVar.getMessagesController();
            jc jcVar = new jc((byte) 10);
            long j = this.b;
            messagesController.j(j, user, i, null, eVar, false, jcVar, null, new rg1(j4cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override // mi7
    public final void i(boolean z) {
        ov1 ov1Var = ((q6c) this.c).s;
        if (zo8.A(ov1Var)) {
            ov1Var.Ha(this.b, false);
        }
    }

    @Override // s27
    public final Object m(b17 b17Var, a07 a07Var, int i) {
        try {
            return b17Var.o(a07Var, or5.u(iw6.a(a07Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            bld.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return fte.b(e);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                c2a c2aVar = ((yk3) obj).D0.e0;
                wm3 wm3Var = (wm3) c2aVar.y0.f(j);
                if (wm3Var != null) {
                    c2aVar.y0.l(j);
                    c2aVar.u0.remove(wm3Var);
                    c2aVar.w0.remove(wm3Var);
                    c2aVar.v0.remove(wm3Var);
                    c2aVar.f();
                    vi7.a0(c2aVar.t0).a.c(new ht((Object) c2aVar, j, (byte) 15));
                    break;
                }
                break;
            default:
                ((hk3) obj).a.getMediaDataController().R1(j);
                break;
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        boolean R0;
        j22 j22Var = (j22) this.c;
        x12 x12Var = j22Var.H1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        long j = this.b;
        if (x12Var == chatAttachAlertPhotoLayout || x12Var == j22Var.w1) {
            R0 = j22Var.R0(z, i, i2, j, j22Var.w0());
        } else {
            if (!x12Var.W(z, i, i2, j, j22Var.w0())) {
                j22Var.F4 = true;
                j22Var.dismiss();
            }
            R0 = false;
        }
        dy1 dy1Var = j22Var.m1;
        if (dy1Var != null) {
            dy1Var.f(!R0);
            j22Var.m1 = null;
        }
    }

    public /* synthetic */ u02(ho3 ho3Var, long j, vhc vhcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = vhcVar;
    }

    public /* synthetic */ u02(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    @Override // lf5
    public final void f(TLRPC.User user) {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void e(int i, Drawable drawable) {
    }
}
