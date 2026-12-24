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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si implements f68, my2, we, OnFailureListener, yf9, fwb, u57, xk0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ si(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override // yf9
    public final void a(bl0 bl0Var, List list) {
        cn.g3(new lo7(this.a, (Object) bl0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // xk0
    public final void b(bl0 bl0Var, List list) {
        cn.g3(new lo7(this.a, (Object) list, this.b, this.c, this.d, (Object) bl0Var, this.e, (byte) 18));
    }

    @Override // u57
    public final void c(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        xja xjaVar = (xja) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((t57) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((t57) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = xjaVar.d0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((t57) arrayList.get(i)).a)) != null) {
                        arrayList2.add(pm9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // my2
    public final void d(bl0 bl0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        gm7 gm7Var = (gm7) this.e;
        if (bl0Var.a == 0) {
            tk4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                gm7Var.run();
                return;
            }
            return;
        }
        tk4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + bl0Var.a + " " + bl0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            gm7Var.run();
        }
    }

    @Override // f68
    public final void g(h68 h68Var, int i) {
        el.c((f81) this.a, (h68) this.b, (h68) this.c, (h68) this.d, (h68) this.e);
    }

    @Override // fwb
    public final void k(float f, Canvas canvas, RectF rectF, boolean z) {
        dw8 dw8Var = (dw8) this.a;
        RectF rectF2 = (RectF) this.b;
        zc9 zc9Var = (zc9) this.c;
        RectF rectF3 = (RectF) this.d;
        zc9 zc9Var2 = (zc9) this.e;
        RectF rectF4 = zc9Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = zc9Var2.m;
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
        t79 t79Var = (t79) dw8Var.b;
        int i = ProfileStoriesView.w0;
        t79Var.a(canvas, zc9Var, zc9Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        y45 y45Var = (y45) this.a;
        u45 u45Var = (u45) this.b;
        i73 i73Var = (i73) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        y45Var.getClass();
        for (l73 l73Var : y45Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new q73(u45Var.e).g(y45Var, cancellationSignal, executor, i73Var);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        v01 v01Var = (v01) this.a;
        boolean[] zArr = (boolean[]) this.b;
        u01 u01Var = (u01) this.c;
        kyc kycVar = (kyc) this.d;
        ef[] efVarArr = (ef[]) this.e;
        zArr[0] = true;
        v01Var.h(v01Var.x, u01Var, true);
        kycVar.a(Boolean.TRUE);
        efVarArr[0].dismiss();
    }
}
