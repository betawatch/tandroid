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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh implements q48, jx2, wd, OnFailureListener, ge9, eub, i47, xj0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override // ge9
    public final void a(bk0 bk0Var, List list) {
        cm.f3(new wm7(this.a, (Object) bk0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // xj0
    public final void b(bk0 bk0Var, List list) {
        cm.f3(new wm7(this.a, (Object) list, this.b, this.c, this.d, (Object) bk0Var, this.e, (byte) 19));
    }

    @Override // i47
    public final void c(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        iia iiaVar = (iia) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((h47) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((h47) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = iiaVar.d0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((h47) arrayList.get(i)).a)) != null) {
                        arrayList2.add(vk9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // jx2
    public final void d(bk0 bk0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        rl7 rl7Var = (rl7) this.e;
        if (bk0Var.a == 0) {
            pj4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                rl7Var.run();
                return;
            }
            return;
        }
        pj4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + bk0Var.a + " " + bk0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            rl7Var.run();
        }
    }

    @Override // eub
    public final void f(float f, Canvas canvas, RectF rectF, boolean z) {
        it8 it8Var = (it8) this.a;
        RectF rectF2 = (RectF) this.b;
        ib9 ib9Var = (ib9) this.c;
        RectF rectF3 = (RectF) this.d;
        ib9 ib9Var2 = (ib9) this.e;
        RectF rectF4 = ib9Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = ib9Var2.m;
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
        g69 g69Var = (g69) it8Var.b;
        int i = ProfileStoriesView.w0;
        g69Var.a(canvas, ib9Var, ib9Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // q48
    public final void h(s48 s48Var, int i) {
        ek.c((f71) this.a, (s48) this.b, (s48) this.c, (s48) this.d, (s48) this.e);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        u35 u35Var = (u35) this.a;
        q35 q35Var = (q35) this.b;
        e63 e63Var = (e63) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        u35Var.getClass();
        for (h63 h63Var : u35Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new m63(q35Var.e).g(u35Var, cancellationSignal, executor, e63Var);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        vz0 vz0Var = (vz0) this.a;
        boolean[] zArr = (boolean[]) this.b;
        uz0 uz0Var = (uz0) this.c;
        yvc yvcVar = (yvc) this.d;
        ee[] eeVarArr = (ee[]) this.e;
        zArr[0] = true;
        vz0Var.h(vz0Var.x, uz0Var, true);
        yvcVar.a(Boolean.TRUE);
        eeVarArr[0].dismiss();
    }
}
