// default package

import android.net.Uri;
import android.os.HandlerThread;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.ui.Components.UndoView;
import org.webrtc.VideoFileRenderer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t9f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t9f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        mi4 mi4Var = (mi4) this.b;
        Map map = null;
        ((AtomicReference) mi4Var.d).set(null);
        synchronized (mi4Var) {
            if (((AtomicMarkableReference) mi4Var.c).isMarked()) {
                map = ((fz5) ((AtomicMarkableReference) mi4Var.c).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) mi4Var.c;
                atomicMarkableReference.set((fz5) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            ee4 ee4Var = (ee4) mi4Var.e;
            ((pg7) ee4Var.b).h((String) ee4Var.a, map, mi4Var.b);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                ((HandlerThread) this.b).quitSafely();
                return;
            case 1:
                qaf qafVar = (qaf) this.b;
                qafVar.S1 = true;
                z9f z9fVar = qafVar.T1;
                qafVar.T1 = null;
                if (z9fVar != null) {
                    z9fVar.run();
                    return;
                }
                return;
            case 2:
                paf pafVar = (paf) this.b;
                pafVar.n = false;
                View view = pafVar.h;
                if (view != null) {
                    pafVar.D(view);
                    return;
                }
                return;
            case 3:
                ((zaf) this.b).c.setVisibility(8);
                return;
            case 4:
                ((zr1) this.b).c.presentFragment(new re9());
                return;
            case 5:
                fcf fcfVar = (fcf) this.b;
                rd7 rd7Var = fcfVar.n;
                String string = rd7Var.d4.getString("translating_dialog_languages2", null);
                if (string != null) {
                    for (String str2 : string.split(";")) {
                        String[] split = str2.split("=");
                        if (split.length >= 2) {
                            long parseLong = Long.parseLong(split[0]);
                            String[] split2 = split[1].split(">");
                            if (split2.length == 2) {
                                String str3 = split2[0];
                                String str4 = split2[1];
                                if (str4.length() <= 0 || str4.charAt(str4.length() - 1) != '!') {
                                    z = false;
                                } else {
                                    str4 = sr2.n(1, 0, str4);
                                    z = true;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if ("null".equals(str4)) {
                                    str4 = null;
                                }
                                if (str3 != null) {
                                    fcfVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!fcfVar.A(str3)) {
                                        fcfVar.a.put(parseLong, Boolean.valueOf(!z));
                                        fcfVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        fcfVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = rd7Var.d4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                fcfVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((gcf) this.b).e();
                return;
            case 7:
                for (gcf gcfVar : ((icf) this.b).n) {
                    gcfVar.e();
                }
                return;
            case 8:
                ((vcf) this.b).requestLayout();
                return;
            case 9:
                ((xef) this.b).f();
                return;
            case 10:
                xff xffVar = ((yff) this.b).a;
                if (xffVar != null) {
                    xffVar.o();
                    return;
                }
                return;
            case 11:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.m0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 12:
                tgf tgfVar = (tgf) this.b;
                int i2 = tgf.W1;
                tgfVar.U0();
                return;
            case 13:
                ((fhf) this.b).invalidateSelf();
                return;
            case 14:
                ee4 ee4Var = (ee4) this.b;
                synchronized (((AtomicMarkableReference) ee4Var.h)) {
                    if (((AtomicMarkableReference) ee4Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) ee4Var.h).getReference();
                        ((AtomicMarkableReference) ee4Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((pg7) ee4Var.b).i((String) ee4Var.a, str);
                    return;
                }
                return;
            case 15:
                a();
                return;
            case 16:
                ((rlf) this.b).c();
                return;
            case 17:
                jg4 jg4Var = ((xlf) this.b).b;
                if (jg4Var != null) {
                    jg4Var.b(false, true, false);
                    return;
                }
                return;
            case 18:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 19:
                ((ymf) this.b).c();
                return;
            case 20:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 21:
                jnf jnfVar = (jnf) this.b;
                int i3 = jnf.k0;
                if (jnfVar.W != null) {
                    jnfVar.W = null;
                    jnfVar.b();
                    fs5 fs5Var = jnfVar.a0;
                    jnfVar.a0 = null;
                    if (fs5Var != null) {
                        fs5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ((knf) this.b).invalidateSelf();
                return;
            case 23:
                ((nnf) this.b).setOpen(false);
                return;
            case 24:
                aof aofVar = (aof) this.b;
                m64 m64Var = aofVar.d;
                if (m64Var != null) {
                    m64Var.T0(aofVar.n);
                    aofVar.d.v1(aofVar.n);
                    ArrayList arrayList = aofVar.S;
                    if (arrayList != null) {
                        aofVar.j0(arrayList, aofVar.T);
                    } else {
                        boolean z3 = aofVar.a0;
                        Uri uri = aofVar.W;
                        String str5 = aofVar.Y;
                        if (z3) {
                            aofVar.k0(uri, str5, aofVar.X, aofVar.Z);
                        } else {
                            aofVar.i0(uri, str5);
                        }
                    }
                    aofVar.g0();
                    return;
                }
                return;
            case 25:
                aof aofVar2 = (aof) ((xl9) this.b).f;
                aofVar2.g0.removeCallbacksAndMessages(null);
                aofVar2.O.t0(false, null);
                return;
            case 26:
                cof cofVar = (cof) this.b;
                cofVar.j = null;
                cofVar.c();
                return;
            case 27:
                ((jof) this.b).g = false;
                return;
            case 28:
                ((rof) this.b).b();
                return;
            default:
                vof vofVar = (vof) this.b;
                vofVar.h = 0.0f;
                tn tnVar = vofVar.b;
                if (tnVar != null) {
                    tnVar.u();
                    vofVar.b = null;
                    return;
                }
                return;
        }
    }
}
