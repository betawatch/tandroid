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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements bl, ve, fs3, rz5, rp6, dc7, pw6, v8a, ks7, no5, ds7, bc3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d32(long j, ld0 ld0Var) {
        this.a = (byte) 12;
        this.b = j;
        this.c = ld0Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        boolean R0;
        s42 s42Var = (s42) this.c;
        g42 g42Var = s42Var.K1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var.s1;
        long j = this.b;
        if (g42Var == chatAttachAlertPhotoLayout || g42Var == s42Var.z1) {
            R0 = s42Var.R0(z, i, i2, j, s42Var.w0());
        } else {
            if (!g42Var.W(z, i, i2, j, s42Var.w0())) {
                s42Var.I4 = true;
                s42Var.dismiss();
            }
            R0 = false;
        }
        l02 l02Var = s42Var.p1;
        if (l02Var != null) {
            l02Var.f(!R0);
            s42Var.p1 = null;
        }
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // ks7
    public final void a(String str) {
        lsb lsbVar = (lsb) this.c;
        wp7.w1(lsbVar.d0.a).S1().q(this.b, str, new dsb(lsbVar, (byte) 2));
    }

    @Override // v8a
    public final Object apply(Object obj) {
        ld0 ld0Var = (ld0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = ld0Var.a;
        q29 q29Var = ld0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(r29.a(q29Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(r29.a(q29Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // rp6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 6:
                float[] fArr = FragmentContextView.Z0;
                xoa.B(((iq6) obj).h.K1).q0(voa.d(messageMedia, this.b, null, null, null, null, true, 0));
                break;
            default:
                String str = LaunchActivity.I1;
                xoa.B(((int[]) obj)[0]).q0(voa.d(messageMedia, this.b, null, null, null, null, true, 0));
                break;
        }
    }

    @Override // pw6
    public final boolean c(qw6 qw6Var, boolean z) {
        xfe xfeVar = (xfe) this.c;
        if (!z) {
            return true;
        }
        xfeVar.a(Long.valueOf(this.b), qw6Var);
        return true;
    }

    @Override // bc3
    public final dc3 createDataSource() {
        return new yje(((cke) this.c).h.createDataSource(), this.b);
    }

    @Override // fs3
    public final void d(TLRPC.TL_error tL_error, String str) {
        ege egeVar = (ege) this.c;
        if (str == null) {
            mt3.K(tL_error);
        }
        an.i3(new jt3(egeVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override // no5
    public final void h(int i, ArrayList arrayList) {
        t1e t1eVar = (t1e) this.c;
        e eVar = t1eVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        clc clcVar = new clc();
        clcVar.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            TLRPC.User user = (TLRPC.User) arrayList.get(i2);
            wp7 messagesController = eVar.getMessagesController();
            wd wdVar = new wd((byte) 10);
            long j = this.b;
            messagesController.j(j, user, i, null, eVar, false, wdVar, null, new zi1(t1eVar, clcVar, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            clcVar = clcVar;
        }
    }

    public final void k(long j, Bitmap bitmap) {
        qr8 qr8Var = ((x3a) this.c).k;
        ((y5a) qr8Var.b).i.post(new xo6((Object) qr8Var, this.b + j, (Object) bitmap, (byte) 28));
    }

    @Override // dc7
    public final Object m(ma7 ma7Var, l97 l97Var, int i) {
        try {
            return ma7Var.o(l97Var, r06.u(x57.a(l97Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return wtg.b(e);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                eea eeaVar = ((yp3) obj).G0.h0;
                wr3 wr3Var = (wr3) eeaVar.B0.f(j);
                if (wr3Var != null) {
                    eeaVar.B0.l(j);
                    eeaVar.x0.remove(wr3Var);
                    eeaVar.z0.remove(wr3Var);
                    eeaVar.y0.remove(wr3Var);
                    eeaVar.f();
                    ms7.b0(eeaVar.w0).a.b(new hv((Object) eeaVar, j, (byte) 14));
                    break;
                }
                break;
            default:
                ((hp3) obj).a.getMediaDataController().S1(j);
                break;
        }
    }

    @Override // ds7
    public final void p(boolean z) {
        qx1 qx1Var = ((z3e) this.c).s;
        if (g09.B(qx1Var)) {
            qx1Var.Sa(this.b, false);
        }
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                z21 z21Var = (z21) this.c;
                long j = this.b;
                oz5 o = imageReceiver.o();
                if (z && o != null) {
                    Bitmap bitmap = o.c;
                    if (bitmap == null) {
                        Drawable drawable = o.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    z21Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    break;
                }
                break;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                oz5 o2 = imageReceiver.o();
                if (z && o2 != null && !o2.c.isRecycled()) {
                    Bitmap bitmap2 = o2.c;
                    if (bitmap2 == null) {
                        Drawable drawable2 = o2.d;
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
                        Utilities.e.b(new aj2(j2, bitmap2, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ d32(mt3 mt3Var, long j, ege egeVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = egeVar;
    }

    public /* synthetic */ d32(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void i(ImageReceiver imageReceiver) {
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    @Override // no5
    public final void g(TLRPC.User user) {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void f(int i, Drawable drawable) {
    }
}
