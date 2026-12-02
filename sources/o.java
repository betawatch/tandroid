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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements ed, RequestTimeDelegate, cs, jb9, coc, k78, mi7, gcc, xz0, b01, RequestDelegateTimestamp {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // coc
    public final void a(View view, RectF rectF) {
        ul0 ul0Var = (ul0) this.b;
        WeakReference weakReference = (WeakReference) this.c;
        ul0Var.i(rectF.left, rectF.top);
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override // b01
    public final void b(a01 a01Var) {
        int i;
        a01 a01Var2;
        c01 c01Var = (c01) this.b;
        b01 b01Var = (b01) this.c;
        if (a01Var.a != 0 || c01Var.b != 0) {
            b01Var.b(a01Var);
            return;
        }
        int i2 = a01Var.c;
        String probeListenerAudio = i2 > 0 ? NativeInstance.probeListenerAudio(a01Var.b, i2) : null;
        if (probeListenerAudio == null) {
            a01Var2 = new a01(a01Var.a, a01Var.b, a01Var.c, a01Var.d, 0, a01Var.f);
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
            a01Var2 = new a01(a01Var.a, a01Var.b, a01Var.c, a01Var.d, Math.max(i, 0), hashMap);
        }
        b01Var.b(a01Var2);
    }

    @Override // k78
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                eo0 eo0Var = (eo0) obj2;
                eo0 eo0Var2 = (eo0) obj;
                if (i != 1) {
                    if (i != 3) {
                        eo0Var2.a(null);
                        break;
                    }
                } else {
                    eo0Var.a(null);
                    break;
                }
                break;
            default:
                vhc vhcVar = (vhc) obj2;
                vhc vhcVar2 = (vhc) obj;
                if (i != 1) {
                    if (i != 3) {
                        vhcVar2.a(null);
                        break;
                    }
                } else {
                    vhcVar.a(null);
                    break;
                }
                break;
        }
    }

    @Override // xz0
    public final void cancel() {
        s01 s01Var = (s01) this.b;
        s01Var.b.removeCallbacks((j30) this.c);
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // gcc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((mt0) this.b).p0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            grb grbVar = oVar.Q0;
            if (grbVar != null) {
                boolean w = grbVar.w();
                grb grbVar2 = oVar.Q0;
                if (w) {
                    grbVar2.e(false);
                    return;
                }
                grbVar2.e(false);
            }
            cx adapter = mVar.getAdapter();
            if ((view instanceof lw) && adapter.F != null) {
                lw lwVar = (lw) view;
                if (oVar.I0 == 0) {
                    if ((!lwVar.c || f >= view.getMeasuredWidth() / 2) && !lwVar.d) {
                        TLObject c2 = fg7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = dgc.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new lt(oVar, i2, j));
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
            if (w2 instanceof sw) {
                w2 = ((sw) w2).b;
            }
            if (w2 instanceof TL_iv.pageBlockChannel) {
                fg7.s1(oVar.Y).H3(ae2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                oVar.l(false, true);
                return;
            }
            if (w2 instanceof yw) {
                yw ywVar = (yw) w2;
                oVar.O(ywVar.a.articles.get(ywVar.b).url, null, null);
                return;
            }
            if (w2 instanceof TL_iv.pageBlockDetails) {
                View v = org.telegram.ui.o.v(view);
                if (v instanceof nu) {
                    oVar.d = null;
                    oVar.f = null;
                    if (adapter.e.indexOf(pageBlock) >= 0) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                        pageblockdetails.open = !pageblockdetails.open;
                        int b = adapter.b();
                        adapter.M();
                        int abs = Math.abs(adapter.b() - b);
                        nu nuVar = (nu) v;
                        nuVar.f.a(pageblockdetails.open ? 0.0f : 1.0f);
                        nuVar.invalidate();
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

    @Override // mi7
    public final void i(boolean z) {
        cs0 cs0Var = (cs0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        ov1 j0 = cs0Var.j0();
        if (j0 != null) {
            j0.removeSelfFromStack();
        }
        cs0Var.finishFragment();
        cs0Var.getNotificationCenter().k(or7.J2, Long.valueOf(cs0Var.a), user, null, Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ed
    public final void r(hd hdVar, int i) {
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
                x01 g = hdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new hc(objArr2 == true ? 1 : 0), new p((Object) b1Var, (Object) g, (Object) tL_aiComposeTone, (byte) (objArr == true ? 1 : 0)));
                break;
            case 1:
                ((zm) obj2).i(((boolean[]) obj)[0]);
                break;
            case 2:
                TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                re6 F0 = ue6.D0().F0(m00.i(tL_langPackLanguage.official ? "remote_" : "unofficial_", tL_langPackLanguage.lang_code));
                if (F0 == null) {
                    F0 = new re6();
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
                ue6.D0().c(F0, true, false, false, true, dgc.t0, null);
                launchActivity.y0(true);
                break;
            case 3:
                r82 r82Var = (r82) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                boolean z2 = zArr[1];
                yk3 yk3Var = (yk3) r82Var.b;
                ArrayList arrayList = (ArrayList) r82Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z) {
                        yk3Var.getMessagesController().z4(longValue, yk3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z2) {
                        yk3Var.getMessagesController().V(0, longValue, true);
                    }
                    yk3Var.getMessagesController().u(longValue);
                }
                yk3Var.A3(false);
                break;
            case 4:
                hdVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                break;
            case 5:
                SharedPreferences.Editor edit = fg7.s1(dgc.t0).X3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                break;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((su2) obj).accept(Boolean.FALSE);
                break;
            case 7:
                oi7 oi7Var = (oi7) obj;
                int i4 = ((int[]) obj2)[0];
                if (i4 == 0) {
                    i2 = 900;
                } else if (i4 != 1) {
                    i2 = i4 == 2 ? 28800 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                oi7Var.a(i2);
                break;
            case 8:
                mi miVar = (mi) obj2;
                vhc vhcVar = (vhc) obj;
                String trim = miVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim) ? false : ij.a.matcher(trim.trim()).matches()) {
                    vhcVar.a(trim);
                    hdVar.dismiss();
                    break;
                } else {
                    gl.A3(miVar);
                    break;
                }
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((pu7) obj).getValue();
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
                    r2a.i(dgc.t0).z(encryptedChat, null);
                    vi7 a0 = vi7.a0(dgc.t0);
                    a0.a.c(new ug7(a0, encryptedChat, objArr3 == true ? 1 : 0));
                    break;
                }
                break;
            case 10:
                ((mi7) obj2).i(((boolean[]) obj)[0]);
                break;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((gv6) obj).run();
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
                fz fzVar = (fz) obj2;
                bz bzVar = (bz) obj;
                try {
                    int parseInt = Integer.parseInt(bzVar.getText().toString().trim());
                    fzVar.W0(parseInt);
                    fzVar.T1.setValue(parseInt);
                    hdVar.dismiss();
                    break;
                } catch (Throwable th) {
                    gl.A3(bzVar);
                    zd4.g(th, true);
                    return;
                }
            case 16:
                hdVar.dismiss();
                ((g70) obj2).b0((View) obj, true);
                break;
            case 18:
                ((om0) obj2).j0((HashSet) obj);
                break;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((k7a) obj).run();
                break;
            case 20:
                ((eo0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                break;
            case 25:
                cw0 cw0Var = (cw0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = fg7.s1(cw0Var.N).q1(cw0Var.V);
                ConnectionsManager.getInstance(cw0Var.N).sendRequest(allowsendmessage, new qn0((Object) cw0Var, obj, (Object) hdVar, (byte) 8));
                break;
        }
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        u01 u01Var = (u01) this.b;
        pz0 pz0Var = (pz0) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        u01Var.e.execute(new md7((Object) u01Var, (Object) arrayList, (Object) pz0Var, j2, (byte) 3));
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        gl.d3(new xf2(this.b, j, this.c, (byte) 10));
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
