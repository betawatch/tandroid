// default package

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v29 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v29(Context context, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 22;
        this.b = context;
        this.c = starsTransaction;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        rfd rfdVar;
        TL_stars.SavedStarGift savedStarGift;
        b9b j;
        byte b = 2;
        rfd rfdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        twa twaVar = null;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                y29 y29Var = (y29) this.c;
                Context context = (Context) this.b;
                StringBuilder sb = new StringBuilder();
                String obj = y29Var.a[0].getText().toString();
                String obj2 = y29Var.a[3].getText().toString();
                String obj3 = y29Var.a[2].getText().toString();
                String obj4 = y29Var.a[1].getText().toString();
                String obj5 = y29Var.a[4].getText().toString();
                try {
                    if (y29Var.w != 3) {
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
                        if (y29Var.w == 2) {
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
                            y29Var.b0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        ja6 a = s29.a();
                        a.o(y29Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        y29Var.b0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                t39 t39Var = (t39) this.c;
                Context context2 = (Context) this.b;
                Uri C0 = ol.C0(t39Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        ol.X(context2).startActivityForResult(Intent.createChooser(intent, t39Var.k0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, of6.M0(2131745173, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 3:
                ra9 ra9Var = (ra9) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ArrayList arrayList = ra9Var.O1;
                if (!arrayList.isEmpty()) {
                    r45 r45Var = ra9Var.R1;
                    if (!r45Var.R) {
                        r45Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(uh3.n(tL_myBoost.peer)));
                        }
                        lo0.a(chat.id, arrayList2, new iv0((Object) ra9Var, (Object) chat, (Object) arrayList2, (Object) hashSet, (byte) 17), new km7(ra9Var, (byte) 27));
                        break;
                    }
                }
                break;
            case 4:
                ((xi9) this.c).g0((ai9) this.b);
                break;
            case 5:
                wi9 wi9Var = (wi9) this.c;
                vi9 vi9Var = (vi9) this.b;
                by5 I = by5.I(wi9Var.c, wi9Var.H0, wi9Var.R1);
                I.b(R.drawable.menu_sort_value, of6.M0(2131745853, null), new si9(vi9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, of6.M0(2131745857, null), new si9(vi9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, of6.M0(2131745855, null), new si9(vi9Var, (byte) 5), false);
                I.t = false;
                I.j0 = true;
                I.d0(0.0f, ol.M(-8.0f));
                I.c0();
                break;
            case 6:
                ((gm9) this.c).k0((Context) this.b, view);
                break;
            case 7:
                m5a m5aVar = (m5a) this.c;
                Context context4 = (Context) this.b;
                if (m5aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    j2a j2aVar = new j2a(m5aVar, zArr, b);
                    Pattern pattern = qj.a;
                    if (context4 != null) {
                        int w0 = wtb.w0(null, wtb.j5, false);
                        int w02 = wtb.w0(null, wtb.h5, false);
                        wtb.w0(null, wtb.Aj, false);
                        wtb.w0(null, wtb.Ej, false);
                        wtb.w0(null, wtb.E8, false);
                        wtb.w0(null, wtb.G8, false);
                        wtb.w0(null, wtb.i6, false);
                        int w03 = wtb.w0(null, wtb.Ji, false);
                        int w04 = wtb.w0(null, wtb.Fi, false);
                        int w05 = wtb.w0(null, wtb.Hi, false);
                        rfd rfdVar3 = new rfd(context4, null);
                        ((ky0) rfdVar3.a).u0 = false;
                        ev7 ev7Var = new ev7(context4, null);
                        ev7Var.setTextColor(w0);
                        ev7Var.setTextOffset(ol.M(10.0f));
                        ev7Var.setItemCount(5);
                        vi viVar = new vi(context4, null);
                        viVar.setItemCount(5);
                        viVar.setTextColor(w0);
                        viVar.setTextOffset(-ol.M(10.0f));
                        wi wiVar = new wi(context4, null);
                        wiVar.setItemCount(5);
                        wiVar.setTextColor(w0);
                        wiVar.setTextOffset(-ol.M(34.0f));
                        hi hiVar = new hi(context4, ev7Var, viVar, wiVar, (byte) 4);
                        hiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        hiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(of6.M0(2131745241, null));
                        textView.setTextColor(w0);
                        wt2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new p8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        hiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        xb xbVar = new xb(context4, (byte) 4);
                        linearLayout.addView(ev7Var, sye.l(0.5f, 0, ds7.s4));
                        ev7Var.setMinValue(0);
                        ev7Var.setMaxValue(365);
                        ev7Var.setWrapSelectorWheel(false);
                        ev7Var.setFormatter(new ig((byte) 4));
                        pe peVar = new pe((Object) ev7Var, (Object) viVar, (Object) wiVar, (byte) 2);
                        ev7Var.setOnValueChangedListener(peVar);
                        viVar.setMinValue(0);
                        viVar.setMaxValue(23);
                        linearLayout.addView(viVar, sye.l(0.2f, 0, ds7.s4));
                        viVar.setFormatter(new ig((byte) 5));
                        viVar.setOnValueChangedListener(peVar);
                        wiVar.setMinValue(0);
                        wiVar.setMaxValue(59);
                        wiVar.setValue(0);
                        wiVar.setFormatter(new ig((byte) 6));
                        linearLayout.addView(wiVar, sye.l(0.3f, 0, ds7.s4));
                        wiVar.setOnValueChangedListener(peVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            rfdVar = rfdVar3;
                        } else {
                            long j2 = currentTimeMillis * 1000;
                            rfdVar = rfdVar3;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j2);
                            if (timeInMillis >= 0) {
                                wiVar.setValue(calendar.get(12));
                                viVar.setValue(calendar.get(11));
                                ev7Var.setValue(timeInMillis);
                            }
                        }
                        qj.g(null, null, 0L, 0L, 0, ev7Var, viVar, wiVar);
                        xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                        xbVar.setGravity(17);
                        xbVar.setTextColor(w03);
                        xbVar.setTextSize(1, 14.0f);
                        xbVar.setTypeface(ol.o());
                        int M = ol.M(8.0f);
                        xbVar.setBackgroundDrawable(wtb.i0(M, M, M, M, w04, w05, w05));
                        xbVar.setText(of6.M0(2131745243, null));
                        hiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                        rfd rfdVar4 = rfdVar;
                        rfdVar2 = rfdVar4;
                        xbVar.setOnClickListener(new eg(ev7Var, viVar, wiVar, calendar, j2aVar, rfdVar4, (byte) 1));
                        ky0 ky0Var = (ky0) rfdVar2.a;
                        ky0Var.N = hiVar;
                        ky0Var.show();
                        ky0Var.o0(w02);
                        ky0Var.H(w02);
                    }
                    of ofVar = new of(m5aVar, zArr, (byte) 14);
                    ky0 ky0Var2 = (ky0) rfdVar2.a;
                    ky0Var2.G0 = ofVar;
                    ky0Var2.show();
                    m5aVar.x = ky0Var2;
                    m5aVar.a(false);
                    break;
                }
                break;
            case 8:
                r7a r7aVar = (r7a) this.c;
                g71 g71Var = (g71) this.b;
                HashSet hashSet2 = r7aVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = r7aVar.P1.l;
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
                    g71Var.a(arrayList3);
                    r7aVar.dismiss();
                    break;
                }
                break;
            case 9:
                q7a q7aVar = (q7a) this.c;
                p7a p7aVar = (p7a) this.b;
                s2b s2bVar = q7aVar.c.P1;
                s2bVar.e = !s2bVar.e;
                p7aVar.run();
                s2bVar.k(true);
                break;
            case 10:
                u7a u7aVar = (u7a) this.c;
                jy7 jy7Var = (jy7) this.b;
                if (u7aVar.Q1.g() != 0) {
                    jy7Var.a(new ArrayList(u7aVar.R1.values()));
                    u7aVar.dismiss();
                    break;
                }
                break;
            case 11:
                r9a r9aVar = (r9a) this.c;
                ow9 ow9Var = (ow9) this.b;
                a61 a61Var = r9aVar.l1;
                if (a61Var.e0 && !a61Var.R) {
                    ol.u1(r9aVar.i1);
                    a61Var.setLoading(true);
                    ow9Var.a(r9aVar.u1);
                    break;
                }
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.b;
                sessionsActivity.getClass();
                alertDialog$Builder.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? ds7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                jga jgaVar = sessionsActivity.a;
                if (jgaVar != null) {
                    jgaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new ng2(b2));
                break;
            case 13:
                ara araVar = (ara) this.c;
                q7 q7Var = (q7) this.b;
                if (q7Var.getFilter().h) {
                    if (!q7Var.a.f) {
                        q7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        araVar.X(q7Var.getFilter());
                        break;
                    }
                }
                break;
            case 14:
                nua nuaVar = (nua) this.c;
                mua muaVar = (mua) this.b;
                String str3 = muaVar.a;
                if (muaVar.b0) {
                    if (DictationAsr.y()) {
                        DictationAsr.h0(str3);
                    } else {
                        DictationAsr.j0(str3, !DictationAsr.C(str3));
                    }
                } else if (!muaVar.d0) {
                    if (muaVar.c0) {
                        DictationAsr.N(str3);
                        if (DictationAsr.y()) {
                            DictationAsr.h0(str3);
                        } else {
                            DictationAsr.j0(str3, true);
                        }
                    } else {
                        DictationAsr.t(muaVar.h, str3);
                    }
                }
                muaVar.e();
                nuaVar.h0();
                break;
            case 15:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                editTextBoldCursor.setText(e5b.K0(((Long) this.b).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 16:
                xwa xwaVar = (xwa) this.c;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.b;
                rwa rwaVar = xwaVar.f2;
                int i5 = xwaVar.q2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        twa twaVar2 = new twa(rwaVar.getUpgradeBackdropAttribute(), rwaVar.getUpgradePatternAttribute(), rwaVar.getUpgradeImageViewAttribute());
                        xwaVar.k2 = twaVar2;
                        rwaVar.setPreviewAttributes(twaVar2);
                        xwaVar.W0(2);
                        break;
                    }
                } else {
                    rwaVar.setPreviewingAttributes(arrayList5);
                    xwaVar.W0(1);
                    break;
                }
                break;
            case 17:
                swa swaVar = (swa) this.c;
                twa twaVar3 = (twa) this.b;
                xwa xwaVar2 = swaVar.Q;
                int i6 = xwaVar2.q2;
                rwa rwaVar2 = xwaVar2.f2;
                if (i6 == 1) {
                    xwaVar2.k2 = new twa(rwaVar2.getUpgradeBackdropAttribute(), rwaVar2.getUpgradePatternAttribute(), rwaVar2.getUpgradeImageViewAttribute());
                    xwaVar2.W0(2);
                }
                int i7 = xwaVar2.a2.s;
                twa twaVar4 = xwaVar2.k2;
                if (twaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = twaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = twaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = twaVar4.b;
                    if (i7 == 1) {
                        twaVar = new twa(twaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        twaVar = new twa(stargiftattributebackdrop, twaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        twaVar = new twa(stargiftattributebackdrop, stargiftattributepattern, twaVar3.c);
                    }
                }
                xwaVar2.k2 = twaVar;
                rwaVar2.setPreviewAttributes(twaVar);
                xwaVar2.Y0();
                break;
            case 18:
                p0b p0bVar = (p0b) this.c;
                ii2 ii2Var = (ii2) this.b;
                boolean z = !p0bVar.r3;
                p0bVar.r3 = z;
                ii2Var.c(z, true);
                break;
            case 19:
                k11.w(((p0b) this.c).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.b).fragment_listed_url, false);
                break;
            case 20:
                ((p0b) this.c).o2((CharSequence) this.b);
                break;
            case 21:
                oza ozaVar = (oza) this.c;
                rtb rtbVar = (rtb) this.b;
                if (ozaVar.F.getAlpha() >= 1.0f && !ozaVar.i0 && !ozaVar.k0 && ozaVar.e0 != null) {
                    new xwa(ozaVar.getContext(), rtbVar, ozaVar.a0, ozaVar.d0, ozaVar.e0, true).show();
                    break;
                }
                break;
            case 22:
                k11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 23:
                t6b t6bVar = (t6b) this.c;
                l7b l7bVar = (l7b) this.b;
                o7b o7bVar = t6bVar.e0;
                o7bVar.getOrCreateStoryViewer().G(o7bVar.getParentActivity(), l7bVar.b(), o7bVar.D0, ecb.a(o7bVar.T));
                break;
            case 24:
                x6b x6bVar = (x6b) this.c;
                l86 l86Var = (l86) this.b;
                int i8 = x6bVar.c;
                y6b y6bVar = x6bVar.d;
                jn4 jn4Var = x6bVar.a;
                if (jn4Var.c) {
                    ArrayList arrayList6 = y6bVar.n;
                    mg0 mg0Var = y6bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            b2 = 1;
                        } else if (i9 == i8 || !((x6b) arrayList6.get(i9)).a.c || !((x6b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    y6bVar.f();
                    if (b2 == 0) {
                        jn4Var.setChecked(!jn4Var.b);
                        l86Var.n = jn4Var.b;
                        y6bVar.b.z();
                        if (y6bVar.r.c > 0 && i8 < mg0Var.d.size()) {
                            ((l86) mg0Var.d.get(i8)).n = jn4Var.b;
                            mg0Var.z();
                            break;
                        }
                    } else {
                        ol.A3(jn4Var);
                        break;
                    }
                }
                break;
            case 25:
                e9b e9bVar = (e9b) this.c;
                o62 o62Var = (o62) this.b;
                b9b[] b9bVarArr = e9bVar.I;
                if (b9bVarArr != null && b9bVarArr.length != 0 && e9bVar.J != null && (j = e9bVar.j(e9bVar.o0, e9bVar.p0)) != null) {
                    o62Var.a(j);
                    break;
                }
                break;
            case 26:
                iab iabVar = (iab) this.c;
                q8b q8bVar = (q8b) this.b;
                oy2.e().l(iabVar.r.c2);
                oy2.e().n(q8bVar);
                break;
            case 27:
                leb lebVar = (leb) this.c;
                heb hebVar = (heb) this.b;
                bw3 bw3Var = lebVar.P1;
                try {
                    charSequence = ((ClipboardManager) lebVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(lebVar.getContext());
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
                if (charSequence != null) {
                    bw3Var.d.setText(charSequence.toString());
                    aw3 aw3Var = bw3Var.d;
                    aw3Var.setSelection(0, aw3Var.getText().length());
                }
                hebVar.run();
                break;
            case 28:
                nhb nhbVar = (nhb) this.c;
                new xeb((Activity) this.b, nhbVar.c, true, nhbVar.y0, new yfb(nhbVar, (byte) 21), nhbVar.a).show();
                break;
            default:
                ((wl3) this.c).a((TLRPC.TL_payments_checkedGiftCode) this.b);
                break;
        }
    }

    public /* synthetic */ v29(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
