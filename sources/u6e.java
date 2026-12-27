// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.VoIPFeedbackActivity;
import org.webrtc.VideoFileRenderer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u6e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u6e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        lq4 lq4Var = (lq4) this.b;
        Map map = null;
        ((AtomicReference) lq4Var.c).set(null);
        synchronized (lq4Var) {
            if (((AtomicMarkableReference) lq4Var.b).isMarked()) {
                map = ((ma6) ((AtomicMarkableReference) lq4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) lq4Var.b;
                atomicMarkableReference.set((ma6) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            sl4 sl4Var = (sl4) lq4Var.d;
            ((us7) sl4Var.b).h((String) sl4Var.a, map, lq4Var.a);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        float f;
        boolean z2 = true;
        String str = null;
        switch (this.a) {
            case 0:
                ((y6e) this.b).c.setVisibility(8);
                return;
            case 1:
                ((pu1) this.b).c.presentFragment(new nu9());
                return;
            case 2:
                z7e z7eVar = (z7e) this.b;
                wp7 wp7Var = z7eVar.n;
                String string = wp7Var.d4.getString("translating_dialog_languages2", null);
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
                                    str4 = rw2.n(1, 0, str4);
                                    z = true;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if ("null".equals(str4)) {
                                    str4 = null;
                                }
                                if (str3 != null) {
                                    z7eVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!z7eVar.x(str3)) {
                                        z7eVar.a.put(parseLong, Boolean.valueOf(!z));
                                        z7eVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        z7eVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = wp7Var.d4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                z7eVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((m8e) this.b).requestLayout();
                return;
            case 4:
                ((xae) this.b).f();
                return;
            case 5:
                ybe ybeVar = ((zbe) this.b).a;
                if (ybeVar != null) {
                    ybeVar.a();
                    return;
                }
                return;
            case 6:
                UndoView undoView = (UndoView) this.b;
                int i = UndoView.m0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                wce wceVar = (wce) this.b;
                int i2 = wce.W1;
                wceVar.U0();
                return;
            case 8:
                ((ide) this.b).invalidateSelf();
                return;
            case 9:
                sl4 sl4Var = (sl4) this.b;
                synchronized (((AtomicMarkableReference) sl4Var.h)) {
                    if (((AtomicMarkableReference) sl4Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) sl4Var.h).getReference();
                        ((AtomicMarkableReference) sl4Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((us7) sl4Var.b).i((String) sl4Var.a, str);
                    return;
                }
                return;
            case 10:
                a();
                return;
            case 11:
                co4 co4Var = ((zhe) this.b).b;
                if (co4Var != null) {
                    co4Var.b(false, true, false);
                    return;
                }
                return;
            case 12:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 13:
                ((zie) this.b).c();
                return;
            case 14:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 15:
                lje ljeVar = (lje) this.b;
                int i3 = lje.k0;
                if (ljeVar.W != null) {
                    ljeVar.W = null;
                    ljeVar.b();
                    a36 a36Var = ljeVar.a0;
                    ljeVar.a0 = null;
                    if (a36Var != null) {
                        a36Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((mje) this.b).invalidateSelf();
                return;
            case 17:
                ((pje) this.b).setOpen(false);
                return;
            case 18:
                cke ckeVar = (cke) this.b;
                sd4 sd4Var = ckeVar.d;
                if (sd4Var != null) {
                    sd4Var.T0(ckeVar.n);
                    ckeVar.d.v1(ckeVar.n);
                    ArrayList arrayList = ckeVar.S;
                    if (arrayList != null) {
                        ckeVar.j0(arrayList, ckeVar.T);
                    } else {
                        boolean z3 = ckeVar.a0;
                        Uri uri = ckeVar.W;
                        String str5 = ckeVar.Y;
                        if (z3) {
                            ckeVar.k0(uri, str5, ckeVar.X, ckeVar.Z);
                        } else {
                            ckeVar.i0(uri, str5);
                        }
                    }
                    ckeVar.g0();
                    return;
                }
                return;
            case 19:
                cke ckeVar2 = (cke) ((r2a) this.b).f;
                ckeVar2.g0.removeCallbacksAndMessages(null);
                ckeVar2.O.m(false, null);
                return;
            case 20:
                ((kke) this.b).g = false;
                return;
            case 21:
                ((tke) this.b).b();
                return;
            case 22:
                xke xkeVar = (xke) this.b;
                xkeVar.h = 0.0f;
                fo foVar = xkeVar.b;
                if (foVar != null) {
                    foVar.u();
                    xkeVar.b = null;
                    return;
                }
                return;
            case 23:
                ile ileVar = (ile) this.b;
                qud qudVar = ileVar.O;
                if (ileVar.r) {
                    int l = ileVar.l(ileVar.x);
                    if (l == -1) {
                        return;
                    }
                    float f2 = ileVar.s;
                    float f3 = ileVar.H;
                    if (f2 != f3) {
                        ileVar.s = f3;
                        hle hleVar = ileVar.U;
                        if (hleVar != null) {
                            ((m11) hleVar).e(f3);
                        }
                    }
                    ileVar.r = false;
                    hle hleVar2 = ileVar.U;
                    if (hleVar2 != null) {
                        ((m11) hleVar2).b(l);
                    }
                    if (l == 0) {
                        ileVar.h = true;
                        ileVar.w = ileVar.y - ileVar.h(ileVar.d);
                    } else {
                        ileVar.n = true;
                        ileVar.w = ileVar.y - ileVar.h(ileVar.e);
                    }
                }
                if (ileVar.h) {
                    f = ileVar.d;
                } else if (!ileVar.n) {
                    return;
                } else {
                    f = ileVar.e;
                }
                ileVar.P.c();
                qudVar.g(f, Math.round(Utilities.i(ileVar.a / 2500.0f, 12.0f, 2.0f)));
                qudVar.f(ileVar.y, ile.j(), ileVar.k());
                qudVar.d(ileVar.e(), false);
                ileVar.m();
                return;
            case 24:
                ((coe) this.b).c();
                return;
            case 25:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 26:
                ((ape) this.b).a.y();
                return;
            case 27:
                ((bpe) this.b).a.y();
                return;
            case 28:
                jpe jpeVar = ((zoe) this.b).b;
                jpeVar.O0.e();
                dqe.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                jpeVar.c0.setCornerRadius(-1.0f);
                jpeVar.g0.d.e();
                jpeVar.h0.d.e();
                jpeVar.f0.e();
                jpeVar.b();
                jpeVar.x0.d();
                dqe.W = false;
                jpeVar.H0 = false;
                jpe.p1 = null;
                eqe.d();
                return;
            default:
                hpe hpeVar = (hpe) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!hpeVar.a.q0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
        }
    }
}
