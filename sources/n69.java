// default package

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n69 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n69(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object[] objArr;
        String str;
        fia fiaVar;
        boolean[] zArr;
        mgf mgfVar;
        TL_stars.SavedStarGift savedStarGift;
        rmb j;
        mgf mgfVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        eab eabVar = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF = ProfileActivity.o7;
                q51.e();
                g31.u(profileActivity.getParentActivity(), tL_collectibleInfo.url);
                break;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.o7;
                long j2 = profileActivity2.h1;
                long j3 = profileActivity2.H1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity2.K2;
                uh2 uh2Var = new uh2(j2, j3, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
                uh2Var.b1 = new l79(profileActivity2, chat, uh2Var);
                profileActivity2.presentFragment(uh2Var);
                break;
            case 2:
                qe9 qe9Var = (qe9) this.b;
                j04 j04Var = (j04) this.c;
                if (qe9Var.N.getTag() == null) {
                    int max = (int) Math.max(1.0f, qe9Var.getValue());
                    xp6 xp6Var = (xp6) j04Var.b;
                    TLRPC.User user = (TLRPC.User) j04Var.c;
                    if (xp6Var.getLocationController().h(xp6Var.p0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xp6Var.getParentActivity());
                        alertDialog$Builder.a.V = qo6.M0(2131745009, null);
                        alertDialog$Builder.a.X = qo6.M0(2131745010, null);
                        alertDialog$Builder.j(qo6.M0(2131745011, null), new wg((Object) xp6Var, (Object) user, max, (byte) 8));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        xp6Var.showDialog(alertDialog$Builder.a);
                        objArr = false;
                    } else {
                        xp6Var.R.P = true;
                        xp6Var.c.setImageResource(R.drawable.msg_location_alert2);
                        xp6Var.z0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        xp6Var.getLocationController().o(max, xp6Var.p0, true);
                        objArr = true;
                    }
                    if (objArr != false) {
                        qe9Var.a();
                        break;
                    }
                }
                break;
            case 3:
                df9 df9Var = (df9) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = df9Var.a[0].getText().toString();
                String obj2 = df9Var.a[3].getText().toString();
                String obj3 = df9Var.a[2].getText().toString();
                String obj4 = df9Var.a[1].getText().toString();
                String obj5 = df9Var.a[4].getText().toString();
                try {
                    if (df9Var.w != 3) {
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
                        if (df9Var.w == 2) {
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
                            df9Var.j0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        mj6 a = ye9.a();
                        a.o(df9Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        df9Var.j0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 4:
                zf9 zf9Var = (zf9) this.b;
                Context context2 = (Context) this.c;
                Uri D0 = an.D0(zf9Var.k1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (D0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", D0);
                    try {
                        an.X(context2).startActivityForResult(Intent.createChooser(intent, zf9Var.n0.getText()), 500);
                        break;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                break;
            case 5:
                String str2 = (String) this.b;
                Context context3 = (Context) this.c;
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", str2);
                Intent createChooser = Intent.createChooser(intent2, qo6.M0(2131745014, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 6:
                wm9 wm9Var = (wm9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = wm9Var.R1;
                if (!arrayList.isEmpty()) {
                    xc5 xc5Var = wm9Var.U1;
                    if (!xc5Var.U) {
                        xc5Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(dm3.n(tL_myBoost.peer)));
                        }
                        jq0.a(chat2.id, arrayList2, new bx0((Object) wm9Var, (Object) chat2, (Object) arrayList2, (Object) hashSet, (byte) 18), new gi7(wm9Var, (byte) 28));
                        break;
                    }
                }
                break;
            case 7:
                tu9 tu9Var = (tu9) this.b;
                su9 su9Var = (su9) this.c;
                y66 I = y66.I(tu9Var.c, tu9Var.K0, tu9Var.U1);
                I.b(R.drawable.menu_sort_value, qo6.M0(2131745700, null), new nu9(su9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, qo6.M0(2131745704, null), new nu9(su9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, qo6.M0(2131745702, null), new nu9(su9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, an.M(-8.0f));
                I.c0();
                break;
            case 8:
                ((ey9) this.b).s0((Context) this.c, view);
                break;
            case 9:
                fia fiaVar2 = (fia) this.b;
                Context context4 = (Context) this.c;
                if (fiaVar2.x == null) {
                    boolean[] zArr2 = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    m6a m6aVar = new m6a((Object) fiaVar2, (Object) zArr2, (byte) 6);
                    Pattern pattern = dl.a;
                    if (context4 == null) {
                        fiaVar = fiaVar2;
                        zArr = zArr2;
                    } else {
                        int v0 = ord.v0(null, ord.d5, false);
                        int v02 = ord.v0(null, ord.b5, false);
                        ord.v0(null, ord.sj, false);
                        ord.v0(null, ord.wj, false);
                        ord.v0(null, ord.y8, false);
                        ord.v0(null, ord.A8, false);
                        ord.v0(null, ord.c6, false);
                        int v03 = ord.v0(null, ord.Bi, false);
                        int v04 = ord.v0(null, ord.xi, false);
                        int v05 = ord.v0(null, ord.zi, false);
                        mgf mgfVar3 = new mgf(context4, (krd) null);
                        ((d01) mgfVar3.b).x0 = false;
                        c68 c68Var = new c68(context4, null);
                        c68Var.setTextColor(v0);
                        c68Var.setTextOffset(an.M(10.0f));
                        c68Var.setItemCount(5);
                        ik ikVar = new ik(context4, null);
                        ikVar.setItemCount(5);
                        ikVar.setTextColor(v0);
                        ikVar.setTextOffset(-an.M(10.0f));
                        jk jkVar = new jk(context4, null);
                        jkVar.setItemCount(5);
                        jkVar.setTextColor(v0);
                        jkVar.setTextOffset(-an.M(34.0f));
                        uj ujVar = new uj(context4, c68Var, ikVar, jkVar, (byte) 4);
                        ujVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        ujVar.addView(frameLayout, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(qo6.M0(2131745082, null));
                        textView.setTextColor(v0);
                        sw2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        ujVar.addView(linearLayout, tzg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context4, (byte) 4);
                        linearLayout.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
                        c68Var.setMinValue(0);
                        c68Var.setMaxValue(365);
                        c68Var.setWrapSelectorWheel(false);
                        c68Var.setFormatter(new vh((byte) 5));
                        dg dgVar = new dg((Object) c68Var, (Object) ikVar, (Object) jkVar, (byte) 2);
                        c68Var.setOnValueChangedListener(dgVar);
                        ikVar.setMinValue(0);
                        ikVar.setMaxValue(23);
                        linearLayout.addView(ikVar, tzg.l(0.2f, 0, e38.s4));
                        ikVar.setFormatter(new vh((byte) 6));
                        ikVar.setOnValueChangedListener(dgVar);
                        jkVar.setMinValue(0);
                        jkVar.setMaxValue(59);
                        jkVar.setValue(0);
                        jkVar.setFormatter(new vh((byte) 7));
                        linearLayout.addView(jkVar, tzg.l(0.3f, 0, e38.s4));
                        jkVar.setOnValueChangedListener(dgVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            fiaVar = fiaVar2;
                            zArr = zArr2;
                            mgfVar = mgfVar3;
                        } else {
                            mgfVar = mgfVar3;
                            long j4 = currentTimeMillis * 1000;
                            fiaVar = fiaVar2;
                            zArr = zArr2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                jkVar.setValue(calendar.get(12));
                                ikVar.setValue(calendar.get(11));
                                c68Var.setValue(timeInMillis);
                            }
                        }
                        dl.g(null, null, 0L, 0L, 0, c68Var, ikVar, jkVar);
                        acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(an.o());
                        int M = an.M(8.0f);
                        acVar.setBackgroundDrawable(ord.h0(M, M, M, M, v04, v05, v05));
                        acVar.setText(qo6.M0(2131745084, null));
                        ujVar.addView(acVar, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                        mgf mgfVar4 = mgfVar;
                        mgfVar2 = mgfVar4;
                        acVar.setOnClickListener(new rh(c68Var, ikVar, jkVar, calendar, m6aVar, mgfVar4, (byte) 1));
                        d01 d01Var = (d01) mgfVar2.b;
                        d01Var.Q = ujVar;
                        d01Var.show();
                        d01Var.p0(v02);
                        d01Var.E(v02);
                    }
                    bh bhVar = new bh(fiaVar, zArr, (byte) 14);
                    d01 d01Var2 = (d01) mgfVar2.b;
                    d01Var2.J0 = bhVar;
                    d01Var2.show();
                    fiaVar.x = d01Var2;
                    fiaVar.a(false);
                    break;
                }
                break;
            case 10:
                mka mkaVar = (mka) this.b;
                f91 f91Var = (f91) this.c;
                HashSet hashSet2 = mkaVar.T1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = mkaVar.S1.l;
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
                    f91Var.a(arrayList3);
                    mkaVar.dismiss();
                    break;
                }
                break;
            case 11:
                lka lkaVar = (lka) this.b;
                kka kkaVar = (kka) this.c;
                jgb jgbVar = lkaVar.c.S1;
                jgbVar.e = !jgbVar.e;
                kkaVar.run();
                jgbVar.k(true);
                break;
            case 12:
                pka pkaVar = (pka) this.b;
                c18 c18Var = (c18) this.c;
                if (pkaVar.T1.g() != 0) {
                    c18Var.a(new ArrayList(pkaVar.U1.values()));
                    pkaVar.dismiss();
                    break;
                }
                break;
            case 13:
                mma mmaVar = (mma) this.b;
                pu9 pu9Var = (pu9) this.c;
                z71 z71Var = mmaVar.o1;
                if (z71Var.h0 && !z71Var.U) {
                    an.x1(mmaVar.l1);
                    z71Var.setLoading(true);
                    pu9Var.a(mmaVar.x1);
                    break;
                }
                break;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder2 = (AlertDialog$Builder) this.c;
                sessionsActivity.getClass();
                alertDialog$Builder2.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? e38.M2 : num.intValue() == 3 ? 365 : 0;
                guc gucVar = new guc();
                gucVar.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                mta mtaVar = sessionsActivity.a;
                if (mtaVar != null) {
                    mtaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(gucVar, new cj2(b));
                break;
            case 15:
                n4b n4bVar = (n4b) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        n4bVar.X(s7Var.getFilter());
                        break;
                    }
                }
                break;
            case 16:
                z7b z7bVar = (z7b) this.b;
                y7b y7bVar = (y7b) this.c;
                String str3 = y7bVar.a;
                if (y7bVar.p0) {
                    if (DictationAsr.M()) {
                        DictationAsr.C0(str3);
                    } else {
                        DictationAsr.E0(str3, !DictationAsr.Q(str3));
                    }
                } else if (!y7bVar.r0) {
                    if (y7bVar.q0) {
                        DictationAsr.f0(str3);
                        if (DictationAsr.M()) {
                            DictationAsr.C0(str3);
                        } else {
                            DictationAsr.E0(str3, true);
                        }
                    } else {
                        DictationAsr.E(y7bVar.L, str3);
                    }
                }
                y7bVar.f();
                z7bVar.r0();
                break;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(wib.S0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 18:
                iab iabVar = (iab) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                cab cabVar = iabVar.i2;
                int i5 = iabVar.t2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        eab eabVar2 = new eab(cabVar.getUpgradeBackdropAttribute(), cabVar.getUpgradePatternAttribute(), cabVar.getUpgradeImageViewAttribute());
                        iabVar.n2 = eabVar2;
                        cabVar.setPreviewAttributes(eabVar2);
                        iabVar.X0(2);
                        break;
                    }
                } else {
                    cabVar.setPreviewingAttributes(arrayList5);
                    iabVar.X0(1);
                    break;
                }
                break;
            case 19:
                dab dabVar = (dab) this.b;
                eab eabVar3 = (eab) this.c;
                iab iabVar2 = dabVar.T;
                int i6 = iabVar2.t2;
                cab cabVar2 = iabVar2.i2;
                if (i6 == 1) {
                    iabVar2.n2 = new eab(cabVar2.getUpgradeBackdropAttribute(), cabVar2.getUpgradePatternAttribute(), cabVar2.getUpgradeImageViewAttribute());
                    iabVar2.X0(2);
                }
                int i7 = iabVar2.d2.s;
                eab eabVar4 = iabVar2.n2;
                if (eabVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = eabVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = eabVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = eabVar4.b;
                    if (i7 == 1) {
                        eabVar = new eab(eabVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        eabVar = new eab(stargiftattributebackdrop, eabVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        eabVar = new eab(stargiftattributebackdrop, stargiftattributepattern, eabVar3.c);
                    }
                }
                iabVar2.n2 = eabVar;
                cabVar2.setPreviewAttributes(eabVar);
                iabVar2.Z0();
                break;
            case 20:
                ((geb) this.b).v2((CharSequence) this.c);
                break;
            case 21:
                geb gebVar = (geb) this.b;
                al2 al2Var = (al2) this.c;
                boolean z = !gebVar.B3;
                gebVar.B3 = z;
                al2Var.c(z, true);
                break;
            case 22:
                g31.w(((geb) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                break;
            case 23:
                g31.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 24:
                kkb kkbVar = (kkb) this.b;
                clb clbVar = (clb) this.c;
                elb elbVar = kkbVar.h0;
                elbVar.getOrCreateStoryViewer().G(elbVar.getParentActivity(), clbVar.b(), elbVar.G0, vpb.a(elbVar.W));
                break;
            case 25:
                okb okbVar = (okb) this.b;
                nh6 nh6Var = (nh6) this.c;
                int i8 = okbVar.c;
                pkb pkbVar = okbVar.d;
                ht4 ht4Var = okbVar.a;
                if (ht4Var.c) {
                    ArrayList arrayList6 = pkbVar.n;
                    gi0 gi0Var = pkbVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            b = 1;
                        } else if (i9 == i8 || !((okb) arrayList6.get(i9)).a.c || !((okb) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    pkbVar.f();
                    if (b == 0) {
                        ht4Var.setChecked(!ht4Var.b);
                        nh6Var.n = ht4Var.b;
                        pkbVar.b.z();
                        if (pkbVar.r.c > 0 && i8 < gi0Var.d.size()) {
                            ((nh6) gi0Var.d.get(i8)).n = ht4Var.b;
                            gi0Var.z();
                            break;
                        }
                    } else {
                        an.E3(ht4Var);
                        break;
                    }
                }
                break;
            case 26:
                umb umbVar = (umb) this.b;
                m82 m82Var = (m82) this.c;
                rmb[] rmbVarArr = umbVar.L;
                if (rmbVarArr != null && rmbVarArr.length != 0 && umbVar.M != null && (j = umbVar.j(umbVar.r0, umbVar.s0)) != null) {
                    m82Var.a(j);
                    break;
                }
                break;
            case 27:
                xnb xnbVar = (xnb) this.b;
                fmb fmbVar = (fmb) this.c;
                h13.e().l(xnbVar.r.f2);
                h13.e().n(fmbVar);
                break;
            case 28:
                ksb ksbVar = (ksb) this.b;
                lpb lpbVar = (lpb) this.c;
                q04 q04Var = ksbVar.S1;
                try {
                    charSequence = ((ClipboardManager) ksbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ksbVar.getContext());
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
                if (charSequence != null) {
                    q04Var.d.setText(charSequence.toString());
                    p04 p04Var = q04Var.d;
                    p04Var.setSelection(0, p04Var.getText().length());
                }
                lpbVar.run();
                break;
            default:
                lvb lvbVar = (lvb) this.b;
                new wsb((Activity) this.c, lvbVar.c, true, lvbVar.B0, new vtb(lvbVar, (byte) 21), lvbVar.a).show();
                break;
        }
    }
}
