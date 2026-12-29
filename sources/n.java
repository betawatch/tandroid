// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JsPromptResult;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements re, RequestTimeDelegate, ot, rg9, rjf, gd8, tm7, y5f, d11, h11, RequestDelegateTimestamp {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // rjf
    public final void a(View view, RectF rectF) {
        in0 in0Var = (in0) this.b;
        WeakReference weakReference = (WeakReference) this.c;
        in0Var.i(rectF.left, rectF.top);
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // h11
    public final void b(g11 g11Var) {
        int i;
        g11 g11Var2;
        i11 i11Var = (i11) this.b;
        h11 h11Var = (h11) this.c;
        if (g11Var.a != 0 || i11Var.b != 0) {
            h11Var.b(g11Var);
            return;
        }
        int i2 = g11Var.c;
        String probeListenerAudio = i2 > 0 ? NativeInstance.probeListenerAudio(g11Var.b, i2) : null;
        if (probeListenerAudio == null) {
            g11Var2 = new g11(g11Var.a, g11Var.b, g11Var.c, g11Var.d, 0, g11Var.f);
        } else {
            String[] split = probeListenerAudio.split("\n");
            try {
                i = Integer.parseInt(split[0]);
            } catch (NumberFormatException unused) {
                i = 0;
            }
            HashMap hashMap = new HashMap();
            for (int i3 = 1; i3 < split.length; i3++) {
                int lastIndexOf = split[i3].lastIndexOf(61);
                if (lastIndexOf > 0) {
                    try {
                        hashMap.put(split[i3].substring(0, lastIndexOf), Integer.valueOf(Integer.parseInt(split[i3].substring(lastIndexOf + 1))));
                    } catch (NumberFormatException unused2) {
                    }
                }
            }
            g11Var2 = new g11(g11Var.a, g11Var.b, g11Var.c, g11Var.d, Math.max(i, 0), hashMap);
        }
        h11Var.b(g11Var2);
    }

    @Override // d11
    public final void cancel() {
        y11 y11Var = (y11) this.b;
        y11Var.b.removeCallbacks((j20) this.c);
    }

    @Override // gd8
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                rp0 rp0Var = (rp0) obj2;
                rp0 rp0Var2 = (rp0) obj;
                if (i != 1) {
                    if (i != 3) {
                        rp0Var2.a(null);
                        break;
                    }
                } else {
                    rp0Var.a(null);
                    break;
                }
                break;
            default:
                ubf ubfVar = (ubf) obj2;
                ubf ubfVar2 = (ubf) obj;
                if (i != 1) {
                    if (i != 3) {
                        ubfVar2.a(null);
                        break;
                    }
                } else {
                    ubfVar.a(null);
                    break;
                }
                break;
        }
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        l lVar = (l) this.b;
        k kVar = (k) this.c;
        if (lVar.O == null || i - 1 >= 0) {
            yje yjeVar = lVar.T0;
            if (yjeVar != null) {
                boolean w = yjeVar.w();
                yje yjeVar2 = lVar.T0;
                if (w) {
                    yjeVar2.e(false);
                    return;
                }
                yjeVar2.e(false);
            }
            my adapter = kVar.getAdapter();
            if ((view instanceof ux) && adapter.I != null) {
                ux uxVar = (ux) view;
                if (lVar.L0 == 0) {
                    if ((!uxVar.c || f >= view.getMeasuredWidth() / 2) && !uxVar.d) {
                        TLObject g2 = mk7.w1(lVar.b0).g2("previews");
                        if (g2 instanceof s3d) {
                            lVar.N(adapter.I.id, (k2d) g2);
                            return;
                        }
                        int i2 = t9f.w0;
                        long j = adapter.I.id;
                        lVar.Z(true);
                        lwd lwdVar = new lwd();
                        lwdVar.username = "previews";
                        lVar.L0 = ConnectionsManager.getInstance(i2).sendRequest(lwdVar, new wu(lVar, i2, j));
                        return;
                    }
                    return;
                }
                return;
            }
            if (i < 0 || i >= adapter.d.size()) {
                return;
            }
            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
            TL_iv.PageBlock w2 = l.w(pageBlock);
            if (w2 instanceof cy) {
                w2 = ((cy) w2).b;
            }
            if (w2 instanceof TL_iv.pageBlockChannel) {
                mk7.w1(lVar.b0).M3(qe2.K(((TL_iv.pageBlockChannel) w2).channel, false), lVar.Q, 2, null);
                lVar.l(false, true);
                return;
            }
            if (w2 instanceof iy) {
                iy iyVar = (iy) w2;
                lVar.O(iyVar.a.articles.get(iyVar.b).url, null, null);
                return;
            }
            if (w2 instanceof TL_iv.pageBlockDetails) {
                View v = l.v(view);
                if (v instanceof xv) {
                    lVar.d = null;
                    lVar.f = null;
                    if (adapter.e.indexOf(pageBlock) >= 0) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                        pageblockdetails.open = !pageblockdetails.open;
                        int b = adapter.b();
                        adapter.M();
                        int abs = Math.abs(adapter.b() - b);
                        xv xvVar = (xv) v;
                        xvVar.f.a(pageblockdetails.open ? 0.0f : 1.0f);
                        xvVar.invalidate();
                        if (abs != 0) {
                            int i3 = i + 1;
                            if (pageblockdetails.open) {
                                adapter.p(i3, abs);
                            } else {
                                adapter.q(i3, abs);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // y5f
    public final void f(p5c p5cVar) {
        ((ru0) this.b).x0(false, 0L, p5cVar, (TwoStepVerificationActivity) this.c);
    }

    @Override // tm7
    public final void n(boolean z) {
        kt0 kt0Var = (kt0) this.b;
        k2d k2dVar = (k2d) this.c;
        yv1 r0 = kt0Var.r0();
        if (r0 != null) {
            r0.removeSelfFromStack();
        }
        kt0Var.finishFragment();
        kt0Var.getNotificationCenter().k(ex7.L2, Long.valueOf(kt0Var.a), k2dVar, null, Boolean.valueOf(z));
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<z3c> arrayList;
        b21 b21Var = (b21) this.b;
        v01 v01Var = (v01) this.c;
        long j2 = 0;
        if (tLObject instanceof kjd) {
            arrayList = ((kjd) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        b21Var.e.execute(new qh7((Object) b21Var, (Object) arrayList, (Object) v01Var, j2, (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        int i2 = 3600;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj2;
                urb urbVar = (urb) obj;
                e21 h = zeVar.h(-1, true, true);
                h.d();
                xqd xqdVar = new xqd();
                xqdVar.tone = e3i.b(urbVar);
                ConnectionsManager.getInstance(a1Var.a).sendRequestTyped(xqdVar, new lc(objArr2 == true ? 1 : 0), new p((Object) a1Var, (Object) h, (Object) urbVar, (byte) (objArr == true ? 1 : 0)));
                break;
            case 1:
                zeVar.dismiss();
                ((x0) obj2).a(((EditText) obj).getText().toString());
                break;
            case 2:
                SharedPreferences.Editor edit = mk7.w1(t9f.w0).c4.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                break;
            case 3:
                ((AtomicBoolean) obj2).set(true);
                ((pv2) obj).accept(Boolean.FALSE);
                break;
            case 4:
                vm7 vm7Var = (vm7) obj;
                int i3 = ((int[]) obj2)[0];
                if (i3 == 0) {
                    i2 = 900;
                } else if (i3 != 1) {
                    i2 = i3 == 2 ? 28800 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                vm7Var.a(i2);
                break;
            case 5:
                xj xjVar = (xj) obj2;
                ubf ubfVar = (ubf) obj;
                String trim = xjVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim) ? false : qk.a.matcher(trim.trim()).matches()) {
                    ubfVar.a(trim);
                    zeVar.dismiss();
                    break;
                } else {
                    nm.E3(xjVar);
                    break;
                }
            case 6:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i4 = encryptedChat.ttl;
                int value = ((c08) obj).getValue();
                if (value >= 0 && value < 16) {
                    encryptedChat.ttl = value;
                } else if (value == 16) {
                    encryptedChat.ttl = 30;
                } else if (value == 17) {
                    encryptedChat.ttl = 60;
                } else if (value == 18) {
                    encryptedChat.ttl = 3600;
                } else if (value == 19) {
                    encryptedChat.ttl = 86400;
                } else if (value == 20) {
                    encryptedChat.ttl = 604800;
                }
                if (i4 != encryptedChat.ttl) {
                    t7a.i(t9f.w0).z(encryptedChat, null);
                    cn7 c0 = cn7.c0(t9f.w0);
                    c0.a.b(new zk7(c0, encryptedChat, objArr3 == true ? 1 : 0));
                    break;
                }
                break;
            case 7:
                ((tm7) obj2).n(((boolean[]) obj)[0]);
                break;
            case 8:
                f92 f92Var = (f92) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                boolean z2 = zArr[1];
                an3 an3Var = (an3) f92Var.b;
                ArrayList arrayList = (ArrayList) f92Var.c;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Long l = (Long) arrayList.get(i5);
                    long longValue = l.longValue();
                    if (z) {
                        an3Var.getMessagesController().E4(longValue, an3Var.getMessagesController().b2(l), null, null, false);
                    }
                    if (z2) {
                        an3Var.getMessagesController().V(0, longValue, true);
                    }
                    an3Var.getMessagesController().u(longValue);
                }
                an3Var.H3(false);
                break;
            case 9:
                fdc fdcVar = (fdc) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                cj6 F0 = fj6.D0().F0(h50.i(fdcVar.official ? "remote_" : "unofficial_", fdcVar.lang_code));
                if (F0 == null) {
                    F0 = new cj6();
                    F0.a = fdcVar.native_name;
                    F0.b = fdcVar.name;
                    F0.c = fdcVar.lang_code;
                    F0.e = fdcVar.base_lang_code;
                    F0.f = fdcVar.plural_code;
                    F0.g = fdcVar.rtl;
                    if (fdcVar.official) {
                        F0.d = "remote";
                    } else {
                        F0.d = "unofficial";
                    }
                }
                fj6.D0().c(F0, true, false, false, true, t9f.w0, null);
                launchActivity.z0(true);
                break;
            case 10:
                ((no) obj2).n(((boolean[]) obj)[0]);
                break;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((qz6) obj).run();
                break;
            case 12:
            case 13:
            case 14:
            case 17:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                boolean[] zArr2 = (boolean[]) obj2;
                JsPromptResult jsPromptResult = (JsPromptResult) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.cancel();
                    break;
                }
                break;
            case 15:
                t00 t00Var = (t00) obj2;
                p00 p00Var = (p00) obj;
                try {
                    int parseInt = Integer.parseInt(p00Var.getText().toString().trim());
                    t00Var.X0(parseInt);
                    t00Var.W1.setValue(parseInt);
                    zeVar.dismiss();
                    break;
                } catch (Throwable th) {
                    nm.E3(p00Var);
                    ug4.g(th, true);
                    return;
                }
            case 16:
                zeVar.dismiss();
                ((y80) obj2).j0((View) obj, true);
                break;
            case 18:
                ((do0) obj2).r0((HashSet) obj);
                break;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((kca) obj).run();
                break;
            case 20:
                ((rp0) obj2).a((umc) obj);
                break;
            case 25:
                hx0 hx0Var = (hx0) obj2;
                yrd yrdVar = new yrd();
                yrdVar.bot = mk7.w1(hx0Var.Q).u1(hx0Var.b0);
                ConnectionsManager.getInstance(hx0Var.Q).sendRequest(yrdVar, new dp0((Object) hx0Var, obj, (Object) zeVar, (byte) 8));
                break;
        }
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        nm.h3(new og2(this.b, j, this.c, (byte) 10));
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
