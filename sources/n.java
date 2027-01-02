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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements te, RequestTimeDelegate, qt, p79, trf, b68, yf7, cef, n01, r01, RequestDelegateTimestamp {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // trf
    public final void a(View view, RectF rectF) {
        zm0 zm0Var = (zm0) this.b;
        WeakReference weakReference = (WeakReference) this.c;
        zm0Var.i(rectF.left, rectF.top);
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // r01
    public final void b(q01 q01Var) {
        int i;
        q01 q01Var2;
        s01 s01Var = (s01) this.b;
        r01 r01Var = (r01) this.c;
        if (q01Var.a != 0 || s01Var.b != 0) {
            r01Var.b(q01Var);
            return;
        }
        int i2 = q01Var.c;
        String probeListenerAudio = i2 > 0 ? NativeInstance.probeListenerAudio(q01Var.b, i2) : null;
        if (probeListenerAudio == null) {
            q01Var2 = new q01(q01Var.a, q01Var.b, q01Var.c, q01Var.d, 0, q01Var.f);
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
            q01Var2 = new q01(q01Var.a, q01Var.b, q01Var.c, q01Var.d, Math.max(i, 0), hashMap);
        }
        r01Var.b(q01Var2);
    }

    @Override // b68
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                xjf xjfVar = (xjf) obj2;
                xjf xjfVar2 = (xjf) obj;
                if (i != 1) {
                    if (i != 3) {
                        xjfVar2.a(null);
                        break;
                    }
                } else {
                    xjfVar.a(null);
                    break;
                }
                break;
            default:
                hp0 hp0Var = (hp0) obj2;
                hp0 hp0Var2 = (hp0) obj;
                if (i != 1) {
                    if (i != 3) {
                        hp0Var2.a(null);
                        break;
                    }
                } else {
                    hp0Var.a(null);
                    break;
                }
                break;
        }
    }

    @Override // n01
    public final void cancel() {
        i11 i11Var = (i11) this.b;
        i11Var.b.removeCallbacks((d20) this.c);
    }

    @Override // cef
    public final void e(yyb yybVar) {
        ((du0) this.b).x0(false, 0L, yybVar, (TwoStepVerificationActivity) this.c);
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        l lVar = (l) this.b;
        k kVar = (k) this.c;
        if (lVar.O == null || i - 1 >= 0) {
            fte fteVar = lVar.T0;
            if (fteVar != null) {
                boolean w = fteVar.w();
                fte fteVar2 = lVar.T0;
                if (w) {
                    fteVar2.e(false);
                    return;
                }
                fteVar2.e(false);
            }
            hy adapter = kVar.getAdapter();
            if ((view instanceof qx) && adapter.I != null) {
                qx qxVar = (qx) view;
                if (lVar.L0 == 0) {
                    if ((!qxVar.c || f >= view.getMeasuredWidth() / 2) && !qxVar.d) {
                        TLObject g2 = rd7.w1(lVar.b0).g2("previews");
                        if (g2 instanceof iad) {
                            lVar.N(adapter.I.id, (w8d) g2);
                            return;
                        }
                        int i2 = yhf.w0;
                        long j = adapter.I.id;
                        lVar.Z(true);
                        s5e s5eVar = new s5e();
                        s5eVar.username = "previews";
                        lVar.L0 = ConnectionsManager.getInstance(i2).sendRequest(s5eVar, new xu(lVar, i2, j));
                        return;
                    }
                    return;
                }
                return;
            }
            if (i < 0 || i >= adapter.d.size()) {
                return;
            }
            oic oicVar = (oic) adapter.d.get(i);
            oic w2 = l.w(oicVar);
            if (w2 instanceof xx) {
                w2 = ((xx) w2).b;
            }
            if (w2 instanceof ajc) {
                rd7.w1(lVar.b0).M3(lc2.K(false, ((ajc) w2).channel), lVar.Q, 2, null);
                lVar.l(false, true);
                return;
            }
            if (w2 instanceof dy) {
                dy dyVar = (dy) w2;
                lVar.O(dyVar.a.articles.get(dyVar.b).url, null, null);
                return;
            }
            if (w2 instanceof ejc) {
                View v = l.v(view);
                if (v instanceof wv) {
                    lVar.d = null;
                    lVar.f = null;
                    if (adapter.e.indexOf(oicVar) >= 0) {
                        ejc ejcVar = (ejc) w2;
                        ejcVar.open = !ejcVar.open;
                        int b = adapter.b();
                        adapter.M();
                        int abs = Math.abs(adapter.b() - b);
                        wv wvVar = (wv) v;
                        wvVar.f.a(ejcVar.open ? 0.0f : 1.0f);
                        wvVar.invalidate();
                        if (abs != 0) {
                            int i3 = i + 1;
                            if (ejcVar.open) {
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

    @Override // yf7
    public final void o(boolean z) {
        ws0 ws0Var = (ws0) this.b;
        w8d w8dVar = (w8d) this.c;
        ku1 r0 = ws0Var.r0();
        if (r0 != null) {
            r0.removeSelfFromStack();
        }
        ws0Var.finishFragment();
        ws0Var.getNotificationCenter().k(jq7.L2, Long.valueOf(ws0Var.a), w8dVar, null, Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        int i2 = 3600;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj2;
                cfb cfbVar = (cfb) obj;
                o11 h = bfVar.h(-1, true, true);
                h.d();
                e0e e0eVar = new e0e();
                e0eVar.tone = hci.b(cfbVar);
                ConnectionsManager.getInstance(a1Var.a).sendRequestTyped(e0eVar, new mc(objArr2 == true ? 1 : 0), new p((Object) a1Var, (Object) h, (Object) cfbVar, (byte) (objArr == true ? 1 : 0)));
                break;
            case 1:
                bfVar.dismiss();
                ((x0) obj2).a(((EditText) obj).getText().toString());
                break;
            case 2:
                SharedPreferences.Editor edit = rd7.w1(yhf.w0).c4.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                break;
            case 3:
                ((AtomicBoolean) obj2).set(true);
                ((dt2) obj).accept(Boolean.FALSE);
                break;
            case 4:
                ag7 ag7Var = (ag7) obj;
                int i3 = ((int[]) obj2)[0];
                if (i3 == 0) {
                    i2 = 900;
                } else if (i3 != 1) {
                    i2 = i3 == 2 ? 28800 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                ag7Var.a(i2);
                break;
            case 5:
                zj zjVar = (zj) obj2;
                xjf xjfVar = (xjf) obj;
                String trim = zjVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim) ? false : sk.a.matcher(trim.trim()).matches()) {
                    xjfVar.a(trim);
                    bfVar.dismiss();
                    break;
                } else {
                    pm.E3(zjVar);
                    break;
                }
            case 6:
                ((yf7) obj2).o(((boolean[]) obj)[0]);
                break;
            case 7:
                eub eubVar = (eub) obj2;
                int i4 = eubVar.ttl;
                int value = ((gt7) obj).getValue();
                if (value >= 0 && value < 16) {
                    eubVar.ttl = value;
                } else if (value == 16) {
                    eubVar.ttl = 30;
                } else if (value == 17) {
                    eubVar.ttl = 60;
                } else if (value == 18) {
                    eubVar.ttl = 3600;
                } else if (value == 19) {
                    eubVar.ttl = 86400;
                } else if (value == 20) {
                    eubVar.ttl = 604800;
                }
                if (i4 != eubVar.ttl) {
                    jx9.i(yhf.w0).z(eubVar, null);
                    hg7 c0 = hg7.c0(yhf.w0);
                    c0.a.b(new ge7(c0, eubVar, b2));
                    break;
                }
                break;
            case 8:
                i72 i72Var = (i72) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                boolean z2 = zArr[1];
                dk3 dk3Var = (dk3) i72Var.b;
                ArrayList arrayList = (ArrayList) i72Var.c;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Long l = (Long) arrayList.get(i5);
                    long longValue = l.longValue();
                    if (z) {
                        dk3Var.getMessagesController().E4(longValue, dk3Var.getMessagesController().b2(l), null, null, false);
                    }
                    if (z2) {
                        dk3Var.getMessagesController().V(0, longValue, true);
                    }
                    dk3Var.getMessagesController().u(longValue);
                }
                dk3Var.H3(false);
                break;
            case 9:
                f8c f8cVar = (f8c) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                jd6 F0 = md6.D0().F0(b50.i(f8cVar.official ? "remote_" : "unofficial_", f8cVar.lang_code));
                if (F0 == null) {
                    F0 = new jd6();
                    F0.a = f8cVar.native_name;
                    F0.b = f8cVar.name;
                    F0.c = f8cVar.lang_code;
                    F0.e = f8cVar.base_lang_code;
                    F0.f = f8cVar.plural_code;
                    F0.g = f8cVar.rtl;
                    if (f8cVar.official) {
                        F0.d = "remote";
                    } else {
                        F0.d = "unofficial";
                    }
                }
                md6.D0().c(F0, true, false, false, true, yhf.w0, null);
                launchActivity.z0(true);
                break;
            case 10:
                ((po) obj2).o(((boolean[]) obj)[0]);
                break;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((ar6) obj).run();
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
                o00 o00Var = (o00) obj2;
                k00 k00Var = (k00) obj;
                try {
                    int parseInt = Integer.parseInt(k00Var.getText().toString().trim());
                    o00Var.X0(parseInt);
                    o00Var.W1.setValue(parseInt);
                    bfVar.dismiss();
                    break;
                } catch (Throwable th) {
                    pm.E3(k00Var);
                    xc4.g(th, true);
                    return;
                }
            case 16:
                bfVar.dismiss();
                ((s80) obj2).h0((View) obj, true);
                break;
            case 18:
                ((un0) obj2).r0((HashSet) obj);
                break;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((z1a) obj).run();
                break;
            case 20:
                ((hp0) obj2).a((zoc) obj);
                break;
            case 25:
                sw0 sw0Var = (sw0) obj2;
                f1e f1eVar = new f1e();
                f1eVar.bot = rd7.w1(sw0Var.Q).u1(sw0Var.b0);
                ConnectionsManager.getInstance(sw0Var.Q).sendRequest(f1eVar, new to0((Object) sw0Var, obj, (Object) bfVar, (byte) 8));
                break;
        }
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, bvb bvbVar, long j) {
        ArrayList<uwb> arrayList;
        l11 l11Var = (l11) this.b;
        f01 f01Var = (f01) this.c;
        long j2 = 0;
        if (tLObject instanceof ksd) {
            arrayList = ((ksd) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        l11Var.e.execute(new qa7((Object) l11Var, (Object) arrayList, (Object) f01Var, j2, (byte) 3));
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        pm.h3(new ge2(this.b, j, this.c, (byte) 10));
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
