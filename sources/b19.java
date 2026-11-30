// default package

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b19 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b19(Context context, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 21;
        this.b = context;
        this.c = starsTransaction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02c7  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String str;
        pdd pddVar;
        TL_stars.SavedStarGift savedStarGift;
        d7b j;
        byte b = 2;
        pdd pddVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        wua wuaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                e19 e19Var = (e19) this.c;
                Context context = (Context) this.b;
                StringBuilder sb = new StringBuilder();
                String obj = e19Var.a[0].getText().toString();
                String obj2 = e19Var.a[3].getText().toString();
                String obj3 = e19Var.a[2].getText().toString();
                String obj4 = e19Var.a[1].getText().toString();
                String obj5 = e19Var.a[4].getText().toString();
                try {
                    if (e19Var.w != 3) {
                        if (!TextUtils.isEmpty(obj)) {
                            sb.append("server=");
                            sb.append(URLEncoder.encode(obj, "UTF-8"));
                        }
                        if (!TextUtils.isEmpty(obj4)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("port=");
                            sb.append(URLEncoder.encode(obj4, "UTF-8"));
                        }
                        if (e19Var.w == 2) {
                            str = "https://t.me/proxy?";
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("secret=");
                            sb.append(URLEncoder.encode(obj5, "UTF-8"));
                        } else {
                            str = "https://t.me/socks?";
                            if (!TextUtils.isEmpty(obj3)) {
                                if (sb.length() != 0) {
                                    sb.append("&");
                                }
                                sb.append("user=");
                                sb.append(URLEncoder.encode(obj3, "UTF-8"));
                            }
                            if (!TextUtils.isEmpty(obj2)) {
                                if (sb.length() != 0) {
                                    sb.append("&");
                                }
                                sb.append("pass=");
                                sb.append(URLEncoder.encode(obj2, "UTF-8"));
                            }
                        }
                        if (sb.length() != 0) {
                            e19Var.a0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        s86 a = y09.a();
                        a.o(e19Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        e19Var.a0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                z19 z19Var = (z19) this.c;
                Context context2 = (Context) this.b;
                Uri C0 = hl.C0(z19Var.l1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        hl.X(context2).startActivityForResult(Intent.createChooser(intent, z19Var.m0.getText()), 500);
                        break;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                break;
            case 2:
                String str2 = (String) this.c;
                Context context3 = (Context) this.b;
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", str2);
                Intent createChooser = Intent.createChooser(intent2, xd6.M0(2131745178, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 3:
                x89 x89Var = (x89) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ArrayList arrayList = x89Var.S1;
                if (!arrayList.isEmpty()) {
                    a35 a35Var = x89Var.V1;
                    if (!a35Var.R) {
                        a35Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(ig3.n(tL_myBoost.peer)));
                        }
                        on0.a(chat.id, arrayList2, new ku0((Object) x89Var, (Object) chat, (Object) arrayList2, (Object) hashSet, (byte) 17), new uk7(x89Var, (byte) 27));
                        break;
                    }
                }
                break;
            case 4:
                ((eh9) this.c).f0((hg9) this.b);
                break;
            case 5:
                dh9 dh9Var = (dh9) this.c;
                ch9 ch9Var = (ch9) this.b;
                jw5 I = jw5.I(dh9Var.c, dh9Var.J0, dh9Var.V1);
                I.b(R.drawable.menu_sort_value, xd6.M0(2131745858, null), new zg9(ch9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, xd6.M0(2131745862, null), new zg9(ch9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, xd6.M0(2131745860, null), new zg9(ch9Var, (byte) 5), false);
                I.t = false;
                I.j0 = true;
                I.d0(0.0f, hl.M(-8.0f));
                I.c0();
                break;
            case 6:
                ((nk9) this.c).j0((Context) this.b, view);
                break;
            case 7:
                u3a u3aVar = (u3a) this.c;
                Context context4 = (Context) this.b;
                if (u3aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    r0a r0aVar = new r0a(u3aVar, zArr, b);
                    Pattern pattern = jj.a;
                    if (context4 != null) {
                        int w0 = xrb.w0(null, xrb.j5, false);
                        int w02 = xrb.w0(null, xrb.h5, false);
                        xrb.w0(null, xrb.Aj, false);
                        xrb.w0(null, xrb.Ej, false);
                        xrb.w0(null, xrb.E8, false);
                        xrb.w0(null, xrb.G8, false);
                        xrb.w0(null, xrb.i6, false);
                        int w03 = xrb.w0(null, xrb.Ji, false);
                        int w04 = xrb.w0(null, xrb.Fi, false);
                        int w05 = xrb.w0(null, xrb.Hi, false);
                        pdd pddVar3 = new pdd(context4, (trb) null);
                        ((nx0) pddVar3.b).w0 = false;
                        kt7 kt7Var = new kt7(context4, null);
                        kt7Var.setTextColor(w0);
                        kt7Var.setTextOffset(hl.M(10.0f));
                        kt7Var.setItemCount(5);
                        oi oiVar = new oi(context4, null);
                        oiVar.setItemCount(5);
                        oiVar.setTextColor(w0);
                        oiVar.setTextOffset(-hl.M(10.0f));
                        pi piVar = new pi(context4, null);
                        piVar.setItemCount(5);
                        piVar.setTextColor(w0);
                        piVar.setTextOffset(-hl.M(34.0f));
                        ai aiVar = new ai(context4, kt7Var, oiVar, piVar, (byte) 4);
                        aiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        aiVar.addView(frameLayout, rwe.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(xd6.M0(2131745246, null));
                        textView.setTextColor(w0);
                        ls2.s(textView, 1, 20.0f);
                        frameLayout.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new p8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        aiVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        xb xbVar = new xb(context4, (byte) 4);
                        linearLayout.addView(kt7Var, rwe.l(0.5f, 0, lq7.s4));
                        kt7Var.setMinValue(0);
                        kt7Var.setMaxValue(365);
                        kt7Var.setWrapSelectorWheel(false);
                        kt7Var.setFormatter(new bg((byte) 4));
                        ie ieVar = new ie((Object) kt7Var, (Object) oiVar, (Object) piVar, (byte) 2);
                        kt7Var.setOnValueChangedListener(ieVar);
                        oiVar.setMinValue(0);
                        oiVar.setMaxValue(23);
                        linearLayout.addView(oiVar, rwe.l(0.2f, 0, lq7.s4));
                        oiVar.setFormatter(new bg((byte) 5));
                        oiVar.setOnValueChangedListener(ieVar);
                        piVar.setMinValue(0);
                        piVar.setMaxValue(59);
                        piVar.setValue(0);
                        piVar.setFormatter(new bg((byte) 6));
                        linearLayout.addView(piVar, rwe.l(0.3f, 0, lq7.s4));
                        piVar.setOnValueChangedListener(ieVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            pddVar = pddVar3;
                        } else {
                            long j2 = currentTimeMillis * 1000;
                            pddVar = pddVar3;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j2);
                            if (timeInMillis >= 0) {
                                piVar.setValue(calendar.get(12));
                                oiVar.setValue(calendar.get(11));
                                kt7Var.setValue(timeInMillis);
                            }
                        }
                        jj.g(null, null, 0L, 0L, 0, kt7Var, oiVar, piVar);
                        xbVar.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                        xbVar.setGravity(17);
                        xbVar.setTextColor(w03);
                        xbVar.setTextSize(1, 14.0f);
                        xbVar.setTypeface(hl.o());
                        int M = hl.M(8.0f);
                        xbVar.setBackgroundDrawable(xrb.i0(M, M, M, M, w04, w05, w05));
                        xbVar.setText(xd6.M0(2131745248, null));
                        aiVar.addView(xbVar, rwe.t(-1, 48, 83, 16, 15, 16, 16));
                        pdd pddVar4 = pddVar;
                        pddVar2 = pddVar4;
                        xbVar.setOnClickListener(new xf(kt7Var, oiVar, piVar, calendar, r0aVar, pddVar4, (byte) 1));
                        nx0 nx0Var = (nx0) pddVar2.b;
                        nx0Var.O = aiVar;
                        nx0Var.show();
                        nx0Var.t0(w02);
                        nx0Var.K(w02);
                    }
                    gf gfVar = new gf(u3aVar, zArr, (byte) 14);
                    nx0 nx0Var2 = (nx0) pddVar2.b;
                    nx0Var2.I0 = gfVar;
                    nx0Var2.show();
                    u3aVar.x = nx0Var2;
                    u3aVar.a(false);
                    break;
                }
                break;
            case 8:
                z5a z5aVar = (z5a) this.c;
                j61 j61Var = (j61) this.b;
                HashSet hashSet2 = z5aVar.U1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = z5aVar.T1.l;
                        int size2 = arrayList4.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                Object obj7 = arrayList4.get(i2);
                                i2++;
                                savedStarGift = (TL_stars.SavedStarGift) obj7;
                                int i3 = savedStarGift.msg_id;
                                if ((i3 == 0 || i3 != longValue) && savedStarGift.saved_id != longValue) {
                                }
                            } else {
                                savedStarGift = null;
                            }
                        }
                        if (savedStarGift != null) {
                            arrayList3.add(savedStarGift);
                        }
                    }
                    j61Var.a(arrayList3);
                    z5aVar.dismiss();
                    break;
                }
                break;
            case 9:
                y5a y5aVar = (y5a) this.c;
                x5a x5aVar = (x5a) this.b;
                v0b v0bVar = y5aVar.c.T1;
                v0bVar.e = !v0bVar.e;
                x5aVar.run();
                v0bVar.k(true);
                break;
            case 10:
                c6a c6aVar = (c6a) this.c;
                pw7 pw7Var = (pw7) this.b;
                if (c6aVar.U1.g() != 0) {
                    pw7Var.a(new ArrayList(c6aVar.V1.values()));
                    c6aVar.dismiss();
                    break;
                }
                break;
            case 11:
                z7a z7aVar = (z7a) this.c;
                wu9 wu9Var = (wu9) this.b;
                d51 d51Var = z7aVar.p1;
                if (d51Var.e0 && !d51Var.R) {
                    hl.u1(z7aVar.m1);
                    d51Var.setLoading(true);
                    wu9Var.a(z7aVar.y1);
                    break;
                }
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.b;
                sessionsActivity.getClass();
                alertDialog$Builder.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? lq7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                qea qeaVar = sessionsActivity.a;
                if (qeaVar != null) {
                    qeaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new hf2(r13));
                break;
            case 13:
                qsa qsaVar = (qsa) this.c;
                psa psaVar = (psa) this.b;
                if (psaVar.a0) {
                    boolean y = DictationAsr.y();
                    String str3 = psaVar.a;
                    if (y) {
                        DictationAsr.c0(str3);
                    } else {
                        boolean A = DictationAsr.A(str3);
                        StringBuilder sb2 = new StringBuilder();
                        String[] I2 = DictationAsr.I();
                        int length = I2.length;
                        while (r13 < length) {
                            String str4 = I2[r13];
                            if (str4.equals(str3)) {
                                r13 = A ? r13 + 1 : (byte) 0;
                                if (sb2.length() > 0) {
                                    sb2.append(',');
                                }
                                sb2.append(str4);
                            } else {
                                if (!DictationAsr.A(str4)) {
                                }
                                if (sb2.length() > 0) {
                                }
                                sb2.append(str4);
                            }
                        }
                        SharedPreferences.Editor putString = ef7.e1().edit().putString("asr_langs", sb2.toString());
                        if (sb2.length() == 0) {
                            putString.putBoolean("asr_auto", true);
                        }
                        putString.apply();
                    }
                } else if (!psaVar.b0) {
                    DictationAsr.t(psaVar.h);
                }
                psaVar.e();
                qsaVar.f0();
                break;
            case 14:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                editTextBoldCursor.setText(h3b.J0(((Long) this.b).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 15:
                ava avaVar = (ava) this.c;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.b;
                uua uuaVar = avaVar.j2;
                int i5 = avaVar.u2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        wua wuaVar2 = new wua(uuaVar.getUpgradeBackdropAttribute(), uuaVar.getUpgradePatternAttribute(), uuaVar.getUpgradeImageViewAttribute());
                        avaVar.o2 = wuaVar2;
                        uuaVar.setPreviewAttributes(wuaVar2);
                        avaVar.c1(2);
                        break;
                    }
                } else {
                    uuaVar.setPreviewingAttributes(arrayList5);
                    avaVar.c1(1);
                    break;
                }
                break;
            case 16:
                vua vuaVar = (vua) this.c;
                wua wuaVar3 = (wua) this.b;
                ava avaVar2 = vuaVar.Q;
                int i6 = avaVar2.u2;
                uua uuaVar2 = avaVar2.j2;
                if (i6 == 1) {
                    avaVar2.o2 = new wua(uuaVar2.getUpgradeBackdropAttribute(), uuaVar2.getUpgradePatternAttribute(), uuaVar2.getUpgradeImageViewAttribute());
                    avaVar2.c1(2);
                }
                int i7 = avaVar2.e2.s;
                wua wuaVar4 = avaVar2.o2;
                if (wuaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = wuaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = wuaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = wuaVar4.b;
                    if (i7 == 1) {
                        wuaVar = new wua(wuaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        wuaVar = new wua(stargiftattributebackdrop, wuaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        wuaVar = new wua(stargiftattributebackdrop, stargiftattributepattern, wuaVar3.c);
                    }
                }
                avaVar2.o2 = wuaVar;
                uuaVar2.setPreviewAttributes(wuaVar);
                avaVar2.e1();
                break;
            case 17:
                sya syaVar = (sya) this.c;
                ch2 ch2Var = (ch2) this.b;
                boolean z2 = !syaVar.v3;
                syaVar.v3 = z2;
                ch2Var.c(z2, true);
                break;
            case 18:
                n01.w(((sya) this.c).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.b).fragment_listed_url, false);
                break;
            case 19:
                ((sya) this.c).u2((CharSequence) this.b);
                break;
            case 20:
                rxa rxaVar = (rxa) this.c;
                trb trbVar = (trb) this.b;
                if (rxaVar.F.getAlpha() >= 1.0f && !rxaVar.i0 && !rxaVar.k0 && rxaVar.e0 != null) {
                    new ava(rxaVar.getContext(), trbVar, rxaVar.a0, rxaVar.d0, rxaVar.e0, true).show();
                    break;
                }
                break;
            case 21:
                n01.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 22:
                v4b v4bVar = (v4b) this.c;
                n5b n5bVar = (n5b) this.b;
                q5b q5bVar = v4bVar.e0;
                q5bVar.getOrCreateStoryViewer().G(q5bVar.getParentActivity(), n5bVar.b(), q5bVar.D0, hab.a(q5bVar.T));
                break;
            case 23:
                z4b z4bVar = (z4b) this.c;
                v66 v66Var = (v66) this.b;
                int i8 = z4bVar.c;
                a5b a5bVar = z4bVar.d;
                tl4 tl4Var = z4bVar.a;
                if (tl4Var.c) {
                    ArrayList arrayList6 = a5bVar.n;
                    pf0 pf0Var = a5bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            z = true;
                        } else if (i9 == i8 || !((z4b) arrayList6.get(i9)).a.c || !((z4b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    a5bVar.f();
                    if (!z) {
                        tl4Var.setChecked(!tl4Var.b);
                        v66Var.n = tl4Var.b;
                        a5bVar.b.z();
                        if (a5bVar.r.c > 0 && i8 < pf0Var.d.size()) {
                            ((v66) pf0Var.d.get(i8)).n = tl4Var.b;
                            pf0Var.z();
                            break;
                        }
                    } else {
                        hl.A3(tl4Var);
                        break;
                    }
                }
                break;
            case 24:
                g7b g7bVar = (g7b) this.c;
                j52 j52Var = (j52) this.b;
                d7b[] d7bVarArr = g7bVar.I;
                if (d7bVarArr != null && d7bVarArr.length != 0 && g7bVar.J != null && (j = g7bVar.j(g7bVar.o0, g7bVar.p0)) != null) {
                    j52Var.a(j);
                    break;
                }
                break;
            case 25:
                l8b l8bVar = (l8b) this.c;
                s6b s6bVar = (s6b) this.b;
                cx2.e().l(l8bVar.r.g2);
                cx2.e().n(s6bVar);
                break;
            case 26:
                ocb ocbVar = (ocb) this.c;
                u0b u0bVar = (u0b) this.b;
                nu3 nu3Var = ocbVar.T1;
                try {
                    charSequence = ((ClipboardManager) ocbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ocbVar.getContext());
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
                if (charSequence != null) {
                    nu3Var.d.setText(charSequence.toString());
                    mu3 mu3Var = nu3Var.d;
                    mu3Var.setSelection(0, mu3Var.getText().length());
                }
                u0bVar.run();
                break;
            case 27:
                qfb qfbVar = (qfb) this.c;
                new bdb((Activity) this.b, qfbVar.c, true, qfbVar.y0, new aeb(qfbVar, (byte) 21), qfbVar.a).show();
                break;
            case 28:
                ((lk3) this.c).a((TLRPC.TL_payments_checkedGiftCode) this.b);
                break;
            default:
                ((lk3) this.c).a((TLRPC.Chat) this.b);
                break;
        }
    }

    public /* synthetic */ b19(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
