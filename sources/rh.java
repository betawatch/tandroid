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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh implements py7, dw2, vd, OnFailureListener, o79, mmb, py6, lj0 {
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

    @Override // o79
    public final void a(qj0 qj0Var, List list) {
        bm.f3(new hh7(this.a, (Object) qj0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // lj0
    public final void b(qj0 qj0Var, List list) {
        bm.f3(new hh7(this.a, (Object) list, this.b, this.c, this.d, (Object) qj0Var, this.e, (byte) 19));
    }

    @Override // dw2
    public final void d(qj0 qj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        cg7 cg7Var = (cg7) this.e;
        if (qj0Var.a == 0) {
            cg4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                cg7Var.run();
                return;
            }
            return;
        }
        cg4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + qj0Var.a + " " + qj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            cg7Var.run();
        }
    }

    @Override // mmb
    public final void g(float f, Canvas canvas, RectF rectF, boolean z) {
        lv8 lv8Var = (lv8) this.a;
        RectF rectF2 = (RectF) this.b;
        q49 q49Var = (q49) this.c;
        RectF rectF3 = (RectF) this.d;
        q49 q49Var2 = (q49) this.e;
        RectF rectF4 = q49Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = q49Var2.m;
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
        nz8 nz8Var = (nz8) lv8Var.b;
        int i = ProfileStoriesView.t0;
        nz8Var.a(canvas, q49Var, q49Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // py6
    public final void i(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        paa paaVar = (paa) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((oy6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((oy6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = paaVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((oy6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(ae9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // py7
    public final void k(ry7 ry7Var, int i) {
        dk.c((o61) this.a, (ry7) this.b, (ry7) this.c, (ry7) this.d, (ry7) this.e);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        hz0 hz0Var = (hz0) this.a;
        boolean[] zArr = (boolean[]) this.b;
        gz0 gz0Var = (gz0) this.c;
        cnc cncVar = (cnc) this.d;
        de[] deVarArr = (de[]) this.e;
        zArr[0] = true;
        hz0Var.h(hz0Var.x, gz0Var, true);
        cncVar.a(Boolean.TRUE);
        deVarArr[0].dismiss();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        tz4 tz4Var = (tz4) this.a;
        pz4 pz4Var = (pz4) this.b;
        a53 a53Var = (a53) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        tz4Var.getClass();
        for (d53 d53Var : tz4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new i53(pz4Var.e).g(tz4Var, cancellationSignal, executor, a53Var);
    }
}
