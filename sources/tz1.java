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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz1 implements qk, te, im3, zo5, me6, em6, x07, hl6, sr9, fg7, ke5, yf7, n63 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tz1(long j, pc0 pc0Var) {
        this.a = (byte) 13;
        this.b = j;
        this.c = pc0Var;
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // fg7
    public final void a(String str) {
        e7b e7bVar = (e7b) this.c;
        rd7.w1(e7bVar.d0.a).S1().q(this.b, str, new w6b(e7bVar, (byte) 2));
    }

    @Override // sr9
    public final Object apply(Object obj) {
        pc0 pc0Var = (pc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = pc0Var.a;
        uo8 uo8Var = pc0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(vo8.a(uo8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(vo8.a(uo8Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // hl6
    public final boolean b(il6 il6Var, boolean z) {
        qjf qjfVar = (qjf) this.c;
        if (!z) {
            return true;
        }
        qjfVar.a(Long.valueOf(this.b), il6Var);
        return true;
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // n63
    public final p63 createDataSource() {
        return new wnf(((aof) this.c).h.createDataSource(), this.b);
    }

    @Override // me6
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 6:
                float[] fArr = FragmentContextView.Z0;
                u6a.B(((cf6) obj).h.K1).q0(s6a.d(fecVar, this.b, null, null, null, null, true, 0));
                break;
            default:
                String str = LaunchActivity.I1;
                u6a.B(((int[]) obj)[0]).q0(s6a.d(fecVar, this.b, null, null, null, null, true, 0));
                break;
        }
    }

    @Override // em6
    public final dsb e(dsb dsbVar) {
        lm6 lm6Var = (lm6) this.c;
        long j = this.b;
        synchronized (lm6Var) {
            lm6Var.e.remove(Long.valueOf(j));
        }
        return lm6Var.i(j);
    }

    @Override // im3
    public final void f(bvb bvbVar, String str) {
        xjf xjfVar = (xjf) this.c;
        if (str == null) {
            on3.L(bvbVar);
        }
        pm.i3(new ln3(xjfVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override // ke5
    public final void h(int i, ArrayList arrayList) {
        wq1 wq1Var = (wq1) this.c;
        e eVar = (n6f) wq1Var.c;
        int size = arrayList.size();
        int[] iArr = new int[1];
        qnd qndVar = new qnd();
        qndVar.updates = new p8d();
        int i2 = 0;
        while (i2 < size) {
            w8d w8dVar = (w8d) arrayList.get(i2);
            rd7 messagesController = eVar.getMessagesController();
            ud udVar = new ud((byte) 10);
            long j = this.b;
            messagesController.j(j, w8dVar, i, null, eVar, false, udVar, null, new tg1(wq1Var, qndVar, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            qndVar = qndVar;
        }
    }

    @Override // x07
    public final Object k(gz6 gz6Var, ey6 ey6Var, int i) {
        try {
            return gz6Var.o(ey6Var, xp5.u(pu6.a(ey6Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return fyh.b(e);
        }
    }

    public final void m(long j, Bitmap bitmap) {
        dk8 dk8Var = ((cn9) this.c).k;
        ((bp9) dk8Var.b).i.post(new vd6((Object) dk8Var, this.b + j, (Object) bitmap, (byte) 29));
    }

    @Override // yf7
    public final void o(boolean z) {
        ku1 ku1Var = ((c8f) this.c).s;
        if (qm8.B(ku1Var)) {
            ku1Var.Sa(this.b, false);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                uw9 uw9Var = ((dk3) obj).G0.h0;
                am3 am3Var = (am3) uw9Var.B0.f(j);
                if (am3Var != null) {
                    uw9Var.B0.l(j);
                    uw9Var.x0.remove(am3Var);
                    uw9Var.z0.remove(am3Var);
                    uw9Var.y0.remove(am3Var);
                    uw9Var.f();
                    hg7.c0(uw9Var.w0).a.b(new uu((Object) uw9Var, j, (byte) 14));
                    break;
                }
                break;
            default:
                ((ki3) obj).a.getMediaDataController().S1(j);
                break;
        }
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        boolean R0;
        f12 f12Var = (f12) this.c;
        t02 t02Var = f12Var.K1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
        long j = this.b;
        if (t02Var == chatAttachAlertPhotoLayout || t02Var == f12Var.z1) {
            R0 = f12Var.R0(z, i, i2, j, f12Var.w0());
        } else {
            if (!t02Var.W(z, i, i2, j, f12Var.w0())) {
                f12Var.I4 = true;
                f12Var.dismiss();
            }
            R0 = false;
        }
        fx1 fx1Var = f12Var.p1;
        if (fx1Var != null) {
            fx1Var.f(!R0);
            f12Var.p1 = null;
        }
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                j11 j11Var = (j11) this.c;
                long j = this.b;
                xo5 o = imageReceiver.o();
                if (z && o != null) {
                    Bitmap bitmap = o.c;
                    if (bitmap == null) {
                        Drawable drawable = o.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    j11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    break;
                }
                break;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                xo5 o2 = imageReceiver.o();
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
                        Utilities.e.b(new ie2(j2, bitmap2, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ tz1(on3 on3Var, long j, xjf xjfVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = xjfVar;
    }

    public /* synthetic */ tz1(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    private final void l(ImageReceiver imageReceiver) {
    }

    @Override // ke5
    public final void g(w8d w8dVar) {
    }

    private final void c(int i, Drawable drawable) {
    }

    private final void i(int i, Drawable drawable) {
    }
}
