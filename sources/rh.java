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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh implements sz7, bw2, vd, OnFailureListener, i99, kob, rz6, lj0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override // i99
    public final void a(pj0 pj0Var, List list) {
        bm.g3(new li7(this.a, (Object) pj0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // lj0
    public final void b(pj0 pj0Var, List list) {
        bm.g3(new li7(this.a, (Object) list, this.b, this.c, this.d, (Object) pj0Var, this.e, (byte) 18));
    }

    @Override // rz6
    public final void c(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        jca jcaVar = (jca) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((qz6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((qz6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = jcaVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((qz6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(vf9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // bw2
    public final void d(pj0 pj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        gg7 gg7Var = (gg7) this.e;
        if (pj0Var.a == 0) {
            zf4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                gg7Var.run();
                return;
            }
            return;
        }
        zf4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + pj0Var.a + " " + pj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            gg7Var.run();
        }
    }

    @Override // sz7
    public final void e(uz7 uz7Var, int i) {
        dk.c((l61) this.a, (uz7) this.b, (uz7) this.c, (uz7) this.d, (uz7) this.e);
    }

    @Override // kob
    public final void g(float f, Canvas canvas, RectF rectF, boolean z) {
        hm8 hm8Var = (hm8) this.a;
        RectF rectF2 = (RectF) this.b;
        k69 k69Var = (k69) this.c;
        RectF rectF3 = (RectF) this.d;
        k69 k69Var2 = (k69) this.e;
        RectF rectF4 = k69Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = k69Var2.m;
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
        c19 c19Var = (c19) hm8Var.b;
        int i = ProfileStoriesView.t0;
        c19Var.a(canvas, k69Var, k69Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        xz4 xz4Var = (xz4) this.a;
        tz4 tz4Var = (tz4) this.b;
        w43 w43Var = (w43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        xz4Var.getClass();
        for (z43 z43Var : xz4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new e53(tz4Var.e).g(xz4Var, cancellationSignal, executor, w43Var);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        dz0 dz0Var = (dz0) this.a;
        boolean[] zArr = (boolean[]) this.b;
        cz0 cz0Var = (cz0) this.c;
        cqc cqcVar = (cqc) this.d;
        de[] deVarArr = (de[]) this.e;
        zArr[0] = true;
        dz0Var.h(dz0Var.x, cz0Var, true);
        cqcVar.a(Boolean.TRUE);
        deVarArr[0].dismiss();
    }
}
