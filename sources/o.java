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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements td, RequestTimeDelegate, vs, rd9, uqc, p98, xj7, xec, p01, t01, RequestDelegateTimestamp {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // uqc
    public final void a(View view, RectF rectF) {
        lm0 lm0Var = (lm0) this.b;
        WeakReference weakReference = (WeakReference) this.c;
        lm0Var.i(rectF.left, rectF.top);
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // t01
    public final void b(s01 s01Var) {
        int i;
        s01 s01Var2;
        u01 u01Var = (u01) this.b;
        t01 t01Var = (t01) this.c;
        if (s01Var.a != 0 || u01Var.b != 0) {
            t01Var.b(s01Var);
            return;
        }
        int i2 = s01Var.c;
        String probeListenerAudio = i2 > 0 ? NativeInstance.probeListenerAudio(s01Var.b, i2) : null;
        if (probeListenerAudio == null) {
            s01Var2 = new s01(s01Var.a, s01Var.b, s01Var.c, s01Var.d, 0, s01Var.f);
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
            s01Var2 = new s01(s01Var.a, s01Var.b, s01Var.c, s01Var.d, Math.max(i, 0), hashMap);
        }
        t01Var.b(s01Var2);
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            ttb ttbVar = oVar.Q0;
            if (ttbVar != null) {
                boolean w = ttbVar.w();
                ttb ttbVar2 = oVar.Q0;
                if (w) {
                    ttbVar2.e(false);
                    return;
                }
                ttbVar2.e(false);
            }
            vx adapter = mVar.getAdapter();
            if ((view instanceof ex) && adapter.F != null) {
                ex exVar = (ex) view;
                if (oVar.I0 == 0) {
                    if ((!exVar.c || f >= view.getMeasuredWidth() / 2) && !exVar.d) {
                        TLObject c2 = qh7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = uic.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new eu(oVar, i2, j));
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
            if (w2 instanceof lx) {
                w2 = ((lx) w2).b;
            }
            if (w2 instanceof TL_iv.pageBlockChannel) {
                qh7.s1(oVar.Y).I3(se2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                oVar.l(false, true);
                return;
            }
            if (w2 instanceof rx) {
                rx rxVar = (rx) w2;
                oVar.O(rxVar.a.articles.get(rxVar.b).url, null, null);
                return;
            }
            if (w2 instanceof TL_iv.pageBlockDetails) {
                View v = org.telegram.ui.o.v(view);
                if (v instanceof gv) {
                    oVar.d = null;
                    oVar.f = null;
                    if (adapter.e.indexOf(pageBlock) >= 0) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                        pageblockdetails.open = !pageblockdetails.open;
                        int b = adapter.b();
                        adapter.M();
                        int abs = Math.abs(adapter.b() - b);
                        gv gvVar = (gv) v;
                        gvVar.f.a(pageblockdetails.open ? 0.0f : 1.0f);
                        gvVar.invalidate();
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

    @Override // p01
    public final void cancel() {
        k11 k11Var = (k11) this.b;
        k11Var.b.removeCallbacks((c40) this.c);
    }

    @Override // p98
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                wo0 wo0Var = (wo0) obj2;
                wo0 wo0Var2 = (wo0) obj;
                if (i != 1) {
                    if (i != 3) {
                        wo0Var2.a(null);
                        break;
                    }
                } else {
                    wo0Var.a(null);
                    break;
                }
                break;
            default:
                mkc mkcVar = (mkc) obj2;
                mkc mkcVar2 = (mkc) obj;
                if (i != 1) {
                    if (i != 3) {
                        mkcVar2.a(null);
                        break;
                    }
                } else {
                    mkcVar.a(null);
                    break;
                }
                break;
        }
    }

    @Override // xec
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((eu0) this.b).p0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override // xj7
    public final void i(boolean z) {
        us0 us0Var = (us0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        gw1 j0 = us0Var.j0();
        if (j0 != null) {
            j0.removeSelfFromStack();
        }
        us0Var.finishFragment();
        us0Var.getNotificationCenter().k(yt7.L2, Long.valueOf(us0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // td
    public final void r(wd wdVar, int i) {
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
                p11 j = wdVar.j(-1, true, true);
                j.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new sc(objArr2 == true ? 1 : 0), new p((Object) b1Var, (Object) j, (Object) tL_aiComposeTone, (byte) (objArr == true ? 1 : 0)));
                break;
            case 1:
                ((sn) obj2).i(((boolean[]) obj)[0]);
                break;
            case 2:
                TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                cg6 F0 = fg6.D0().F0(f10.i(tL_langPackLanguage.official ? "remote_" : "unofficial_", tL_langPackLanguage.lang_code));
                if (F0 == null) {
                    F0 = new cg6();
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
                fg6.D0().c(F0, true, false, false, true, uic.t0, null);
                launchActivity.y0(true);
                break;
            case 3:
                j92 j92Var = (j92) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                boolean z2 = zArr[1];
                xl3 xl3Var = (xl3) j92Var.b;
                ArrayList arrayList = (ArrayList) j92Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z) {
                        xl3Var.getMessagesController().A4(longValue, xl3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z2) {
                        xl3Var.getMessagesController().V(0, longValue, true);
                    }
                    xl3Var.getMessagesController().u(longValue);
                }
                xl3Var.z3(false);
                break;
            case 4:
                wdVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                break;
            case 5:
                SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                break;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((pv2) obj).accept(Boolean.FALSE);
                break;
            case 7:
                zj7 zj7Var = (zj7) obj;
                int i4 = ((int[]) obj2)[0];
                if (i4 == 0) {
                    i2 = 900;
                } else if (i4 != 1) {
                    i2 = i4 == 2 ? 28800 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                zj7Var.a(i2);
                break;
            case 8:
                bj bjVar = (bj) obj2;
                mkc mkcVar = (mkc) obj;
                String trim = bjVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim) ? false : xj.a.matcher(trim.trim()).matches()) {
                    mkcVar.a(trim);
                    wdVar.dismiss();
                    break;
                } else {
                    ul.B3(bjVar);
                    break;
                }
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((ww7) obj).getValue();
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
                    z4a.i(uic.t0).z(encryptedChat, null);
                    gk7 a0 = gk7.a0(uic.t0);
                    a0.a.b(new fi7(a0, encryptedChat, objArr3 == true ? 1 : 0));
                    break;
                }
                break;
            case 10:
                ((xj7) obj2).i(((boolean[]) obj)[0]);
                break;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((rw6) obj).run();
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
                yz yzVar = (yz) obj2;
                uz uzVar = (uz) obj;
                try {
                    int parseInt = Integer.parseInt(uzVar.getText().toString().trim());
                    yzVar.W0(parseInt);
                    yzVar.T1.setValue(parseInt);
                    wdVar.dismiss();
                    break;
                } catch (Throwable th) {
                    ul.B3(uzVar);
                    if4.g(th, true);
                    return;
                }
            case 16:
                wdVar.dismiss();
                ((z70) obj2).b0((View) obj, true);
                break;
            case 18:
                ((gn0) obj2).j0((HashSet) obj);
                break;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((r9a) obj).run();
                break;
            case 20:
                ((wo0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                break;
            case 25:
                uw0 uw0Var = (uw0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = qh7.s1(uw0Var.N).q1(uw0Var.V);
                ConnectionsManager.getInstance(uw0Var.N).sendRequest(allowsendmessage, new io0((Object) uw0Var, obj, (Object) wdVar, (byte) 8));
                break;
        }
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        m11 m11Var = (m11) this.b;
        h01 h01Var = (h01) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        m11Var.e.execute(new ye7((Object) m11Var, (Object) arrayList, (Object) h01Var, j2, (byte) 3));
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        ul.e3(new pg2(this.b, j, this.c, (byte) 10));
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
