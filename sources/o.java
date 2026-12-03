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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements md, RequestTimeDelegate, ps, ac9, woc, z78, fj7, adc, j01, n01, RequestDelegateTimestamp {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // woc
    public final void a(View view, RectF rectF) {
        gm0 gm0Var = (gm0) this.b;
        WeakReference weakReference = (WeakReference) this.c;
        gm0Var.i(rectF.left, rectF.top);
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // n01
    public final void b(m01 m01Var) {
        int i;
        m01 m01Var2;
        o01 o01Var = (o01) this.b;
        n01 n01Var = (n01) this.c;
        if (m01Var.a != 0 || o01Var.b != 0) {
            n01Var.b(m01Var);
            return;
        }
        int i2 = m01Var.c;
        String probeListenerAudio = i2 > 0 ? NativeInstance.probeListenerAudio(m01Var.b, i2) : null;
        if (probeListenerAudio == null) {
            m01Var2 = new m01(m01Var.a, m01Var.b, m01Var.c, m01Var.d, 0, m01Var.f);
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
            m01Var2 = new m01(m01Var.a, m01Var.b, m01Var.c, m01Var.d, Math.max(i, 0), hashMap);
        }
        n01Var.b(m01Var2);
    }

    @Override // z78
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                qo0 qo0Var = (qo0) obj2;
                qo0 qo0Var2 = (qo0) obj;
                if (i != 1) {
                    if (i != 3) {
                        qo0Var2.a(null);
                        break;
                    }
                } else {
                    qo0Var.a(null);
                    break;
                }
                break;
            default:
                pic picVar = (pic) obj2;
                pic picVar2 = (pic) obj;
                if (i != 1) {
                    if (i != 3) {
                        picVar2.a(null);
                        break;
                    }
                } else {
                    picVar.a(null);
                    break;
                }
                break;
        }
    }

    @Override // j01
    public final void cancel() {
        e11 e11Var = (e11) this.b;
        e11Var.b.removeCallbacks((w30) this.c);
    }

    @Override // ac9
    public final boolean f0(View view) {
        return false;
    }

    @Override // adc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((yt0) this.b).p0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override // ac9
    public final void h(float f, float f2, int i, View view) {
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            yrb yrbVar = oVar.Q0;
            if (yrbVar != null) {
                boolean w = yrbVar.w();
                yrb yrbVar2 = oVar.Q0;
                if (w) {
                    yrbVar2.e(false);
                    return;
                }
                yrbVar2.e(false);
            }
            px adapter = mVar.getAdapter();
            if ((view instanceof yw) && adapter.F != null) {
                yw ywVar = (yw) view;
                if (oVar.I0 == 0) {
                    if ((!ywVar.c || f >= view.getMeasuredWidth() / 2) && !ywVar.d) {
                        TLObject c2 = yg7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = xgc.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new yt(oVar, i2, j));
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
            TL_iv.PageBlock w2 = org.telegram.ui.o.w(pageBlock);
            if (w2 instanceof fx) {
                w2 = ((fx) w2).b;
            }
            if (w2 instanceof TL_iv.pageBlockChannel) {
                yg7.s1(oVar.Y).G3(ne2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                oVar.l(false, true);
                return;
            }
            if (w2 instanceof lx) {
                lx lxVar = (lx) w2;
                oVar.O(lxVar.a.articles.get(lxVar.b).url, null, null);
                return;
            }
            if (w2 instanceof TL_iv.pageBlockDetails) {
                View v = org.telegram.ui.o.v(view);
                if (v instanceof av) {
                    oVar.d = null;
                    oVar.f = null;
                    if (adapter.e.indexOf(pageBlock) >= 0) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                        pageblockdetails.open = !pageblockdetails.open;
                        int b = adapter.b();
                        adapter.M();
                        int abs = Math.abs(adapter.b() - b);
                        av avVar = (av) v;
                        avVar.f.a(pageblockdetails.open ? 0.0f : 1.0f);
                        avVar.invalidate();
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

    @Override // fj7
    public final void i(boolean z) {
        os0 os0Var = (os0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        bw1 j0 = os0Var.j0();
        if (j0 != null) {
            j0.removeSelfFromStack();
        }
        os0Var.finishFragment();
        os0Var.getNotificationCenter().k(ds7.J2, Long.valueOf(os0Var.a), user, null, Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        int i2 = 3600;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                j11 g = pdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new pc(objArr2 == true ? 1 : 0), new p((Object) b1Var, (Object) g, (Object) tL_aiComposeTone, (byte) (objArr == true ? 1 : 0)));
                break;
            case 1:
                ((mn) obj2).i(((boolean[]) obj)[0]);
                break;
            case 2:
                TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                lf6 F0 = of6.D0().F0(z00.i(tL_langPackLanguage.official ? "remote_" : "unofficial_", tL_langPackLanguage.lang_code));
                if (F0 == null) {
                    F0 = new lf6();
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
                of6.D0().c(F0, true, false, false, true, xgc.t0, null);
                launchActivity.y0(true);
                break;
            case 3:
                e92 e92Var = (e92) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                boolean z2 = zArr[1];
                rl3 rl3Var = (rl3) e92Var.b;
                ArrayList arrayList = (ArrayList) e92Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z) {
                        rl3Var.getMessagesController().y4(longValue, rl3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z2) {
                        rl3Var.getMessagesController().V(0, longValue, true);
                    }
                    rl3Var.getMessagesController().u(longValue);
                }
                rl3Var.A3(false);
                break;
            case 4:
                pdVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                break;
            case 5:
                SharedPreferences.Editor edit = yg7.s1(xgc.t0).X3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                break;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((lv2) obj).accept(Boolean.FALSE);
                break;
            case 7:
                hj7 hj7Var = (hj7) obj;
                int i4 = ((int[]) obj2)[0];
                if (i4 == 0) {
                    i2 = 900;
                } else if (i4 != 1) {
                    i2 = i4 == 2 ? 28800 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                hj7Var.a(i2);
                break;
            case 8:
                ui uiVar = (ui) obj2;
                pic picVar = (pic) obj;
                String trim = uiVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim) ? false : qj.a.matcher(trim.trim()).matches()) {
                    picVar.a(trim);
                    pdVar.dismiss();
                    break;
                } else {
                    ol.A3(uiVar);
                    break;
                }
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((ev7) obj).getValue();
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
                    g3a.i(xgc.t0).z(encryptedChat, null);
                    oj7 a0 = oj7.a0(xgc.t0);
                    a0.a.c(new nh7(a0, encryptedChat, objArr3 == true ? 1 : 0));
                    break;
                }
                break;
            case 10:
                ((fj7) obj2).i(((boolean[]) obj)[0]);
                break;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((zv6) obj).run();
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
                sz szVar = (sz) obj2;
                oz ozVar = (oz) obj;
                try {
                    int parseInt = Integer.parseInt(ozVar.getText().toString().trim());
                    szVar.W0(parseInt);
                    szVar.T1.setValue(parseInt);
                    pdVar.dismiss();
                    break;
                } catch (Throwable th) {
                    ol.A3(ozVar);
                    ue4.g(th, true);
                    return;
                }
            case 16:
                pdVar.dismiss();
                ((t70) obj2).b0((View) obj, true);
                break;
            case 18:
                ((an0) obj2).j0((HashSet) obj);
                break;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((y7a) obj).run();
                break;
            case 20:
                ((qo0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                break;
            case 25:
                ow0 ow0Var = (ow0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = yg7.s1(ow0Var.N).q1(ow0Var.V);
                ConnectionsManager.getInstance(ow0Var.N).sendRequest(allowsendmessage, new co0((Object) ow0Var, obj, (Object) pdVar, (byte) 8));
                break;
        }
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        g11 g11Var = (g11) this.b;
        b01 b01Var = (b01) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        g11Var.e.execute(new ee7((Object) g11Var, (Object) arrayList, (Object) b01Var, j2, (byte) 3));
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        ol.d3(new kg2(this.b, j, this.c, (byte) 10));
    }

    @Override // ac9
    public final void J(View view, float f, float f2) {
    }
}
