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
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi implements a08, nv2, re, OnFailureListener, o89, fmb, wz6, bk0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override // o89
    public final void a(fk0 fk0Var, List list) {
        nm.h3(new di7(this.a, (Object) fk0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // nv2
    public final void b(fk0 fk0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        qg7 qg7Var = (qg7) this.e;
        if (fk0Var.a == 0) {
            ug4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                qg7Var.run();
                return;
            }
            return;
        }
        ug4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + fk0Var.a + " " + fk0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            qg7Var.run();
        }
    }

    @Override // wz6
    public final void c(String str, ArrayList arrayList) {
        lsb lsbVar;
        qba qbaVar = (qba) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((vz6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((vz6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = qbaVar.d0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (lsbVar = (lsb) hashMap.get(((vz6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(af9.b(lsbVar));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // bk0
    public final void e(fk0 fk0Var, List list) {
        nm.h3(new di7(this.a, (Object) list, this.b, this.c, this.d, (Object) fk0Var, this.e, (byte) 17));
    }

    @Override // a08
    public final void f(c08 c08Var, int i) {
        qk.c((w61) this.a, (c08) this.b, (c08) this.c, (c08) this.d, (c08) this.e);
    }

    @Override // fmb
    public final void l(float f, Canvas canvas, RectF rectF, boolean z) {
        v87 v87Var = (v87) this.a;
        RectF rectF2 = (RectF) this.b;
        r59 r59Var = (r59) this.c;
        RectF rectF3 = (RectF) this.d;
        r59 r59Var2 = (r59) this.e;
        RectF rectF4 = r59Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = r59Var2.m;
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
        r09 r09Var = (r09) v87Var.b;
        int i = ProfileStoriesView.w0;
        r09Var.a(canvas, r59Var, r59Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        t05 t05Var = (t05) this.a;
        p05 p05Var = (p05) this.b;
        d43 d43Var = (d43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        t05Var.getClass();
        for (g43 g43Var : t05Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new l43(p05Var.e).g(t05Var, cancellationSignal, executor, d43Var);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        oz0 oz0Var = (oz0) this.a;
        boolean[] zArr = (boolean[]) this.b;
        nz0 nz0Var = (nz0) this.c;
        ubf ubfVar = (ubf) this.d;
        ze[] zeVarArr = (ze[]) this.e;
        zArr[0] = true;
        oz0Var.h(oz0Var.x, nz0Var, true);
        ubfVar.a(Boolean.TRUE);
        zeVarArr[0].dismiss();
    }
}
