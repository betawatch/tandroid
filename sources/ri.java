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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri implements m58, dy2, ve, OnFailureListener, ve9, avb, z47, uk0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ri(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override // ve9
    public final void a(yk0 yk0Var, List list) {
        an.h3(new mn7(this.a, (Object) yk0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // uk0
    public final void b(yk0 yk0Var, List list) {
        an.h3(new mn7(this.a, (Object) list, this.b, this.c, this.d, (Object) yk0Var, this.e, (byte) 18));
    }

    @Override // z47
    public final void c(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        pia piaVar = (pia) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((y47) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((y47) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = piaVar.d0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((y47) arrayList.get(i)).a)) != null) {
                        arrayList2.add(kl9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // dy2
    public final void e(yk0 yk0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        fl7 fl7Var = (fl7) this.e;
        if (yk0Var.a == 0) {
            lk4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                fl7Var.run();
                return;
            }
            return;
        }
        lk4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + yk0Var.a + " " + yk0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            fl7Var.run();
        }
    }

    @Override // m58
    public final void f(o58 o58Var, int i) {
        dl.c((y71) this.a, (o58) this.b, (o58) this.c, (o58) this.d, (o58) this.e);
    }

    @Override // avb
    public final void k(float f, Canvas canvas, RectF rectF, boolean z) {
        d79 d79Var = (d79) this.a;
        RectF rectF2 = (RectF) this.b;
        wb9 wb9Var = (wb9) this.c;
        RectF rectF3 = (RectF) this.d;
        wb9 wb9Var2 = (wb9) this.e;
        RectF rectF4 = wb9Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = wb9Var2.m;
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
        r69 r69Var = (r69) d79Var.b;
        int i = ProfileStoriesView.w0;
        r69Var.a(canvas, wb9Var, wb9Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        p01 p01Var = (p01) this.a;
        boolean[] zArr = (boolean[]) this.b;
        o01 o01Var = (o01) this.c;
        ege egeVar = (ege) this.d;
        df[] dfVarArr = (df[]) this.e;
        zArr[0] = true;
        p01Var.h(p01Var.x, o01Var, true);
        egeVar.a(Boolean.TRUE);
        dfVarArr[0].dismiss();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        s45 s45Var = (s45) this.a;
        o45 o45Var = (o45) this.b;
        z63 z63Var = (z63) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        s45Var.getClass();
        for (b73 b73Var : s45Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new g73(o45Var.e).g(s45Var, cancellationSignal, executor, z63Var);
    }
}
