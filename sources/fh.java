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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh implements nw7, jv2, nd, OnFailureListener, a59, ojb, pw6, aj0 {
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

    @Override // a59
    public final void a(fj0 fj0Var, List list) {
        pl.e3(new gf7(this.a, (Object) fj0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // aj0
    public final void b(fj0 fj0Var, List list) {
        pl.e3(new gf7(this.a, (Object) list, this.b, this.c, this.d, (Object) fj0Var, this.e, (byte) 19));
    }

    @Override // jv2
    public final void d(fj0 fj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        nd7 nd7Var = (nd7) this.e;
        if (fj0Var.a == 0) {
            ef4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                nd7Var.run();
                return;
            }
            return;
        }
        ef4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + fj0Var.a + " " + fj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            nd7Var.run();
        }
    }

    @Override // pw6
    public final void e(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        g8a g8aVar = (g8a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((ow6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((ow6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = g8aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((ow6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(nb9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // ojb
    public final void f(float f, Canvas canvas, RectF rectF, boolean z) {
        vp8 vp8Var = (vp8) this.a;
        RectF rectF2 = (RectF) this.b;
        z19 z19Var = (z19) this.c;
        RectF rectF3 = (RectF) this.d;
        z19 z19Var2 = (z19) this.e;
        RectF rectF4 = z19Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = z19Var2.m;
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
        bx8 bx8Var = (bx8) vp8Var.b;
        int i = ProfileStoriesView.t0;
        bx8Var.a(canvas, z19Var, z19Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // nw7
    public final void i(pw7 pw7Var, int i) {
        rj.c((b61) this.a, (pw7) this.b, (pw7) this.c, (pw7) this.d, (pw7) this.e);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        xy0 xy0Var = (xy0) this.a;
        boolean[] zArr = (boolean[]) this.b;
        wy0 wy0Var = (wy0) this.c;
        fkc fkcVar = (fkc) this.d;
        qd[] qdVarArr = (qd[]) this.e;
        zArr[0] = true;
        xy0Var.h(xy0Var.x, wy0Var, true);
        fkcVar.a(Boolean.TRUE);
        qdVarArr[0].dismiss();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        sy4 sy4Var = (sy4) this.a;
        oy4 oy4Var = (oy4) this.b;
        f43 f43Var = (f43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        sy4Var.getClass();
        for (i43 i43Var : sy4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new n43(oy4Var.e).g(sy4Var, cancellationSignal, executor, f43Var);
    }
}
