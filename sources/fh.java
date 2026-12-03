// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh implements dv7, kv2, nd, OnFailureListener, r39, bib, fw6, aj0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override // r39
    public final void a(fj0 fj0Var, List list) {
        pl.e3(new we7(this.a, (Object) fj0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // fw6
    public final void b(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        y6a y6aVar = (y6a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((ew6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((ew6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = y6aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((ew6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(ga9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // kv2
    public final void d(fj0 fj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        yc7 yc7Var = (yc7) this.e;
        if (fj0Var.a == 0) {
            ve4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                yc7Var.run();
                return;
            }
            return;
        }
        ve4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + fj0Var.a + " " + fj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            yc7Var.run();
        }
    }

    @Override // dv7
    public final void e(fv7 fv7Var, int i) {
        rj.c((b61) this.a, (fv7) this.b, (fv7) this.c, (fv7) this.d, (fv7) this.e);
    }

    @Override // aj0
    public final void f(fj0 fj0Var, List list) {
        pl.e3(new we7(this.a, (Object) list, this.b, this.c, this.d, (Object) fj0Var, this.e, (byte) 19));
    }

    @Override // bib
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
        yt8 yt8Var = (yt8) this.a;
        RectF rectF2 = (RectF) this.b;
        s09 s09Var = (s09) this.c;
        RectF rectF3 = (RectF) this.d;
        s09 s09Var2 = (s09) this.e;
        RectF rectF4 = s09Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = s09Var2.m;
        rectF3.set(rectF5);
        rectF4.set(rectF);
        try {
            float width = rectF.width() / rectF2.width();
            float centerX = rectF.centerX() - ((((1.0f - f) * 2.0f) + width) * (rectF2.centerX() - rectF3.centerX()));
            float centerY = rectF.centerY();
            float width2 = (rectF3.width() / 2.0f) * width;
            float height = (rectF3.height() / 2.0f) * width;
            rectF5.set(centerX - width2, centerY - height, centerX + width2, centerY + height);
        } catch (Exception unused) {
        }
        uv8 uv8Var = (uv8) yt8Var.b;
        int i = ProfileStoriesView.t0;
        uv8Var.a(canvas, s09Var, s09Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        xy0 xy0Var = (xy0) this.a;
        boolean[] zArr = (boolean[]) this.b;
        wy0 wy0Var = (wy0) this.c;
        qic qicVar = (qic) this.d;
        qd[] qdVarArr = (qd[]) this.e;
        zArr[0] = true;
        xy0Var.h(xy0Var.x, wy0Var, true);
        qicVar.a(Boolean.TRUE);
        qdVarArr[0].dismiss();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ky4 ky4Var = (ky4) this.a;
        gy4 gy4Var = (gy4) this.b;
        f43 f43Var = (f43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        ky4Var.getClass();
        for (i43 i43Var : ky4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new n43(gy4Var.e).g(ky4Var, cancellationSignal, executor, f43Var);
    }
}
