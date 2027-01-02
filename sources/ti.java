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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ti implements et7, bt2, te, OnFailureListener, wz8, p9b, rt6, uj0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ti(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override // wz8
    public final void a(yj0 yj0Var, List list) {
        pm.h3(new lb7(this.a, (Object) yj0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // bt2
    public final void b(yj0 yj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        h97 h97Var = (h97) this.e;
        if (yj0Var.a == 0) {
            xc4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                h97Var.run();
                return;
            }
            return;
        }
        xc4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + yj0Var.a + " " + yj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            h97Var.run();
        }
    }

    @Override // rt6
    public final void c(String str, ArrayList arrayList) {
        tfb tfbVar;
        d1a d1aVar = (d1a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((qt6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((qt6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = d1aVar.d0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tfbVar = (tfb) hashMap.get(((qt6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(a69.b(tfbVar));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // uj0
    public final void d(yj0 yj0Var, List list) {
        pm.h3(new lb7(this.a, (Object) list, this.b, this.c, this.d, (Object) yj0Var, this.e, (byte) 17));
    }

    @Override // et7
    public final void f(gt7 gt7Var, int i) {
        sk.c((e61) this.a, (gt7) this.b, (gt7) this.c, (gt7) this.d, (gt7) this.e);
    }

    @Override // p9b
    public final void i(float f, Canvas canvas, RectF rectF, boolean z) {
        mq6 mq6Var = (mq6) this.a;
        RectF rectF2 = (RectF) this.b;
        cx8 cx8Var = (cx8) this.c;
        RectF rectF3 = (RectF) this.d;
        cx8 cx8Var2 = (cx8) this.e;
        RectF rectF4 = cx8Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = cx8Var2.m;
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
        ls8 ls8Var = (ls8) mq6Var.b;
        int i = ProfileStoriesView.w0;
        ls8Var.a(canvas, cx8Var, cx8Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        jw4 jw4Var = (jw4) this.a;
        fw4 fw4Var = (fw4) this.b;
        l13 l13Var = (l13) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        jw4Var.getClass();
        for (o13 o13Var : jw4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new t13(fw4Var.e).g(jw4Var, cancellationSignal, executor, l13Var);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        yy0 yy0Var = (yy0) this.a;
        boolean[] zArr = (boolean[]) this.b;
        xy0 xy0Var = (xy0) this.c;
        xjf xjfVar = (xjf) this.d;
        bf[] bfVarArr = (bf[]) this.e;
        zArr[0] = true;
        yy0Var.h(yy0Var.x, xy0Var, true);
        xjfVar.a(Boolean.TRUE);
        bfVarArr[0].dismiss();
    }
}
