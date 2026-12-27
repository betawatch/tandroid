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
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements ve, RequestTimeDelegate, cu, en9, rne, qi8, ds7, bae, d21, h21, RequestDelegateTimestamp {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // rne
    public final void a(View view, RectF rectF) {
        eo0 eo0Var = (eo0) this.b;
        WeakReference weakReference = (WeakReference) this.c;
        eo0Var.i(rectF.left, rectF.top);
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // h21
    public final void b(g21 g21Var) {
        int i;
        g21 g21Var2;
        i21 i21Var = (i21) this.b;
        h21 h21Var = (h21) this.c;
        if (g21Var.a != 0 || i21Var.b != 0) {
            h21Var.b(g21Var);
            return;
        }
        int i2 = g21Var.c;
        String probeListenerAudio = i2 > 0 ? NativeInstance.probeListenerAudio(g21Var.b, i2) : null;
        if (probeListenerAudio == null) {
            g21Var2 = new g21(g21Var.a, g21Var.b, g21Var.c, g21Var.d, 0, g21Var.f);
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
            g21Var2 = new g21(g21Var.a, g21Var.b, g21Var.c, g21Var.d, Math.max(i, 0), hashMap);
        }
        h21Var.b(g21Var2);
    }

    @Override // qi8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                oq0 oq0Var = (oq0) obj2;
                oq0 oq0Var2 = (oq0) obj;
                if (i != 1) {
                    if (i != 3) {
                        oq0Var2.a(null);
                        break;
                    }
                } else {
                    oq0Var.a(null);
                    break;
                }
                break;
            default:
                ege egeVar = (ege) obj2;
                ege egeVar2 = (ege) obj;
                if (i != 1) {
                    if (i != 3) {
                        egeVar2.a(null);
                        break;
                    }
                } else {
                    egeVar.a(null);
                    break;
                }
                break;
        }
    }

    @Override // d21
    public final void cancel() {
        y21 y21Var = (y21) this.b;
        y21Var.b.removeCallbacks((y20) this.c);
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        o oVar = (o) this.b;
        m mVar = (m) this.c;
        if (oVar.O == null || i - 1 >= 0) {
            hod hodVar = oVar.T0;
            if (hodVar != null) {
                boolean w = hodVar.w();
                hod hodVar2 = oVar.T0;
                if (w) {
                    hodVar2.e(false);
                    return;
                }
                hodVar2.e(false);
            }
            bz adapter = mVar.getAdapter();
            if ((view instanceof ky) && adapter.I != null) {
                ky kyVar = (ky) view;
                if (oVar.L0 == 0) {
                    if ((!kyVar.c || f >= view.getMeasuredWidth() / 2) && !kyVar.d) {
                        TLObject g2 = wp7.w1(oVar.b0).g2("previews");
                        if (g2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.I.id, (TLRPC.User) g2);
                            return;
                        }
                        int i2 = aee.w0;
                        long j = adapter.I.id;
                        oVar.Z(true);
                        f0d f0dVar = new f0d();
                        f0dVar.username = "previews";
                        oVar.L0 = ConnectionsManager.getInstance(i2).sendRequest(f0dVar, new kv(oVar, i2, j));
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
            TL_iv.PageBlock w2 = o.w(pageBlock);
            if (w2 instanceof ry) {
                w2 = ((ry) w2).b;
            }
            if (w2 instanceof TL_iv.pageBlockChannel) {
                wp7.w1(oVar.b0).O3(xg2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.Q, 2, null);
                oVar.l(false, true);
                return;
            }
            if (w2 instanceof xy) {
                xy xyVar = (xy) w2;
                oVar.O(xyVar.a.articles.get(xyVar.b).url, null, null);
                return;
            }
            if (w2 instanceof TL_iv.pageBlockDetails) {
                View v = o.v(view);
                if (v instanceof lw) {
                    oVar.d = null;
                    oVar.f = null;
                    if (adapter.e.indexOf(pageBlock) >= 0) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                        pageblockdetails.open = !pageblockdetails.open;
                        int b = adapter.b();
                        adapter.M();
                        int abs = Math.abs(adapter.b() - b);
                        lw lwVar = (lw) v;
                        lwVar.f.a(pageblockdetails.open ? 0.0f : 1.0f);
                        lwVar.invalidate();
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

    @Override // bae
    public final void e(w2c w2cVar) {
        ((rv0) this.b).x0(false, 0L, w2cVar, (TwoStepVerificationActivity) this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ve
    public final void o(df dfVar, int i) {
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
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                e31 h = dfVar.h(-1, true, true);
                h.d();
                quc qucVar = new quc();
                qucVar.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(a1Var.a).sendRequestTyped(qucVar, new oc(objArr2 == true ? 1 : 0), new o((Object) a1Var, (Object) h, (Object) tL_aiComposeTone, (byte) (objArr == true ? 1 : 0)));
                break;
            case 1:
                ((ap) obj2).p(((boolean[]) obj)[0]);
                break;
            case 2:
                TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                lo6 F0 = oo6.D0().F0(w50.i(tL_langPackLanguage.official ? "remote_" : "unofficial_", tL_langPackLanguage.lang_code));
                if (F0 == null) {
                    F0 = new lo6();
                    F0.a = tL_langPackLanguage.native_name;
                    F0.b = tL_langPackLanguage.name;
                    F0.c = tL_langPackLanguage.lang_code;
                    F0.e = tL_langPackLanguage.base_lang_code;
                    F0.f = tL_langPackLanguage.plural_code;
                    F0.g = tL_langPackLanguage.rtl;
                    if (tL_langPackLanguage.official) {
                        F0.d = "remote";
                    } else {
                        F0.d = "unofficial";
                    }
                }
                oo6.D0().c(F0, true, false, false, true, aee.w0, null);
                launchActivity.z0(true);
                break;
            case 3:
                db2 db2Var = (db2) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                boolean z2 = zArr[1];
                yp3 yp3Var = (yp3) db2Var.b;
                ArrayList arrayList = (ArrayList) db2Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z) {
                        yp3Var.getMessagesController().G4(longValue, yp3Var.getMessagesController().b2(l), null, null, false);
                    }
                    if (z2) {
                        yp3Var.getMessagesController().V(0, longValue, true);
                    }
                    yp3Var.getMessagesController().u(longValue);
                }
                yp3Var.H3(false);
                break;
            case 4:
                dfVar.dismiss();
                ((ow1) obj2).a(((EditText) obj).getText().toString());
                break;
            case 5:
                SharedPreferences.Editor edit = wp7.w1(aee.w0).c4.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                break;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((fy2) obj).accept(Boolean.FALSE);
                break;
            case 7:
                fs7 fs7Var = (fs7) obj;
                int i4 = ((int[]) obj2)[0];
                if (i4 == 0) {
                    i2 = 900;
                } else if (i4 != 1) {
                    i2 = i4 == 2 ? 28800 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                fs7Var.a(i2);
                break;
            case 8:
                hk hkVar = (hk) obj2;
                ege egeVar = (ege) obj;
                String trim = hkVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim) ? false : dl.a.matcher(trim.trim()).matches()) {
                    egeVar.a(trim);
                    dfVar.dismiss();
                    break;
                } else {
                    an.E3(hkVar);
                    break;
                }
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((o58) obj).getValue();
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
                if (i5 != encryptedChat.ttl) {
                    uea.i(aee.w0).z(encryptedChat, null);
                    ms7 b0 = ms7.b0(aee.w0);
                    b0.a.b(new kq7(b0, encryptedChat, objArr3 == true ? 1 : 0));
                    break;
                }
                break;
            case 10:
                ((ds7) obj2).p(((boolean[]) obj)[0]);
                break;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((t47) obj).run();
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
                i10 i10Var = (i10) obj2;
                e10 e10Var = (e10) obj;
                try {
                    int parseInt = Integer.parseInt(e10Var.getText().toString().trim());
                    i10Var.X0(parseInt);
                    i10Var.W1.setValue(parseInt);
                    dfVar.dismiss();
                    break;
                } catch (Throwable th) {
                    an.E3(e10Var);
                    lk4.g(th, true);
                    return;
                }
            case 16:
                dfVar.dismiss();
                ((o90) obj2).j0((View) obj, true);
                break;
            case 18:
                ((zo0) obj2).r0((HashSet) obj);
                break;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((sja) obj).run();
                break;
            case 20:
                ((oq0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                break;
            case 25:
                hy0 hy0Var = (hy0) obj2;
                svc svcVar = new svc();
                svcVar.bot = wp7.w1(hy0Var.Q).u1(hy0Var.b0);
                ConnectionsManager.getInstance(hy0Var.Q).sendRequest(svcVar, new aq0((Object) hy0Var, obj, (Object) dfVar, (byte) 8));
                break;
        }
    }

    @Override // ds7
    public final void p(boolean z) {
        iu0 iu0Var = (iu0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        qx1 r0 = iu0Var.r0();
        if (r0 != null) {
            r0.removeSelfFromStack();
        }
        iu0Var.finishFragment();
        iu0Var.getNotificationCenter().k(q28.L2, Long.valueOf(iu0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<f2c> arrayList;
        b31 b31Var = (b31) this.b;
        v11 v11Var = (v11) this.c;
        long j2 = 0;
        if (tLObject instanceof znc) {
            arrayList = ((znc) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        b31Var.e.execute(new dn7((Object) b31Var, (Object) arrayList, (Object) v11Var, j2, (byte) 3));
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        an.h3(new yi2(this.b, j, this.c, (byte) 10));
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
