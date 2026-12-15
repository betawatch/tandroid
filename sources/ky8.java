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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ky8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object[] objArr;
        String str;
        a9a a9aVar;
        boolean[] zArr;
        akd akdVar;
        TL_stars.SavedStarGift savedStarGift;
        fdb j;
        byte b = 3;
        akd akdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        t0b t0bVar = null;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF = ProfileActivity.s7;
                e41.e();
                v11.u(profileActivity.getParentActivity(), tL_collectibleInfo.url);
                break;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.s7;
                long j2 = profileActivity2.e1;
                long j3 = profileActivity2.E1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity2.H2;
                xf2 xf2Var = new xf2(j2, j3, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
                xf2Var.Y0 = new gz8(profileActivity2, chat, xf2Var);
                profileActivity2.presentFragment(xf2Var);
                break;
            case 2:
                g69 g69Var = (g69) this.b;
                u64 u64Var = (u64) this.c;
                if (g69Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, g69Var.getValue());
                    nj6 nj6Var = (nj6) u64Var.b;
                    TLRPC.User user = (TLRPC.User) u64Var.c;
                    if (nj6Var.getLocationController().h(nj6Var.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nj6Var.getParentActivity());
                        alertDialog$Builder.a.S = hi6.M0(2131745087, null);
                        alertDialog$Builder.a.U = hi6.M0(2131745088, null);
                        alertDialog$Builder.j(hi6.M0(2131745089, null), new wf((Object) nj6Var, (Object) user, max, (byte) 8));
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                        nj6Var.showDialog(alertDialog$Builder.a);
                        objArr = false;
                    } else {
                        nj6Var.O.M = true;
                        nj6Var.c.setImageResource(R.drawable.msg_location_alert2);
                        nj6Var.s0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        nj6Var.getLocationController().o(max, nj6Var.m0, true);
                        objArr = true;
                    }
                    if (objArr != false) {
                        g69Var.a();
                        break;
                    }
                }
                break;
            case 3:
                t69 t69Var = (t69) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = t69Var.a[0].getText().toString();
                String obj2 = t69Var.a[3].getText().toString();
                String obj3 = t69Var.a[2].getText().toString();
                String obj4 = t69Var.a[1].getText().toString();
                String obj5 = t69Var.a[4].getText().toString();
                try {
                    if (t69Var.w != 3) {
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
                        if (t69Var.w == 2) {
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
                            t69Var.c0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        cd6 a = o69.a();
                        a.o(t69Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        t69Var.c0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 4:
                o79 o79Var = (o79) this.b;
                Context context2 = (Context) this.c;
                Uri C0 = bm.C0(o79Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        bm.X(context2).startActivityForResult(Intent.createChooser(intent, o79Var.k0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, hi6.M0(2131745092, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 6:
                ke9 ke9Var = (ke9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = ke9Var.O1;
                if (!arrayList.isEmpty()) {
                    d75 d75Var = ke9Var.R1;
                    if (!d75Var.R) {
                        d75Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(si3.n(tL_myBoost.peer)));
                        }
                        xo0.a(chat2.id, arrayList2, new tv0((Object) ke9Var, (Object) chat2, (Object) arrayList2, (Object) hashSet, (byte) 18), new lb7(ke9Var, (byte) 28));
                        break;
                    }
                }
                break;
            case 7:
                gm9 gm9Var = (gm9) this.b;
                fm9 fm9Var = (fm9) this.c;
                s06 I = s06.I(gm9Var.c, gm9Var.H0, gm9Var.R1);
                I.b(R.drawable.menu_sort_value, hi6.M0(2131745778, null), new bm9(fm9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, hi6.M0(2131745782, null), new bm9(fm9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, hi6.M0(2131745780, null), new bm9(fm9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, bm.M(-8.0f));
                I.c0();
                break;
            case 8:
                ((tp9) this.b).l0((Context) this.c, view);
                break;
            case 9:
                a9a a9aVar2 = (a9a) this.b;
                Context context4 = (Context) this.c;
                if (a9aVar2.x == null) {
                    boolean[] zArr2 = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    x0a x0aVar = new x0a(a9aVar2, zArr2, b);
                    Pattern pattern = dk.a;
                    if (context4 == null) {
                        a9aVar = a9aVar2;
                        zArr = zArr2;
                    } else {
                        int v0 = cyb.v0(null, cyb.d5, false);
                        int v02 = cyb.v0(null, cyb.b5, false);
                        cyb.v0(null, cyb.sj, false);
                        cyb.v0(null, cyb.wj, false);
                        cyb.v0(null, cyb.y8, false);
                        cyb.v0(null, cyb.A8, false);
                        cyb.v0(null, cyb.c6, false);
                        int v03 = cyb.v0(null, cyb.Bi, false);
                        int v04 = cyb.v0(null, cyb.xi, false);
                        int v05 = cyb.v0(null, cyb.zi, false);
                        akd akdVar3 = new akd(context4, (yxb) null);
                        ((vy0) akdVar3.a).u0 = false;
                        oy7 oy7Var = new oy7(context4, null);
                        oy7Var.setTextColor(v0);
                        oy7Var.setTextOffset(bm.M(10.0f));
                        oy7Var.setItemCount(5);
                        ij ijVar = new ij(context4, null);
                        ijVar.setItemCount(5);
                        ijVar.setTextColor(v0);
                        ijVar.setTextOffset(-bm.M(10.0f));
                        jj jjVar = new jj(context4, null);
                        jjVar.setItemCount(5);
                        jjVar.setTextColor(v0);
                        jjVar.setTextOffset(-bm.M(34.0f));
                        ui uiVar = new ui(context4, oy7Var, ijVar, jjVar, (byte) 4);
                        uiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        uiVar.addView(frameLayout, h3f.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(hi6.M0(2131745160, null));
                        textView.setTextColor(v0);
                        zu2.r(textView, 1, 20.0f);
                        frameLayout.addView(textView, h3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        uiVar.addView(linearLayout, h3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context4, (byte) 4);
                        linearLayout.addView(oy7Var, h3f.l(0.5f, 0, rv7.s4));
                        oy7Var.setMinValue(0);
                        oy7Var.setMaxValue(365);
                        oy7Var.setWrapSelectorWheel(false);
                        oy7Var.setFormatter(new vg((byte) 4));
                        cf cfVar = new cf((Object) oy7Var, (Object) ijVar, (Object) jjVar, (byte) 2);
                        oy7Var.setOnValueChangedListener(cfVar);
                        ijVar.setMinValue(0);
                        ijVar.setMaxValue(23);
                        linearLayout.addView(ijVar, h3f.l(0.2f, 0, rv7.s4));
                        ijVar.setFormatter(new vg((byte) 5));
                        ijVar.setOnValueChangedListener(cfVar);
                        jjVar.setMinValue(0);
                        jjVar.setMaxValue(59);
                        jjVar.setValue(0);
                        jjVar.setFormatter(new vg((byte) 6));
                        linearLayout.addView(jjVar, h3f.l(0.3f, 0, rv7.s4));
                        jjVar.setOnValueChangedListener(cfVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            a9aVar = a9aVar2;
                            zArr = zArr2;
                            akdVar = akdVar3;
                        } else {
                            akdVar = akdVar3;
                            long j4 = currentTimeMillis * 1000;
                            a9aVar = a9aVar2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            zArr = zArr2;
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                jjVar.setValue(calendar.get(12));
                                ijVar.setValue(calendar.get(11));
                                oy7Var.setValue(timeInMillis);
                            }
                        }
                        dk.g(null, null, 0L, 0L, 0, oy7Var, ijVar, jjVar);
                        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(bm.o());
                        int M = bm.M(8.0f);
                        acVar.setBackgroundDrawable(cyb.g0(M, M, M, M, v04, v05, v05));
                        acVar.setText(hi6.M0(2131745162, null));
                        uiVar.addView(acVar, h3f.t(-1, 48, 83, 16, 15, 16, 16));
                        akd akdVar4 = akdVar;
                        akdVar2 = akdVar4;
                        acVar.setOnClickListener(new rg(oy7Var, ijVar, jjVar, calendar, x0aVar, akdVar4, (byte) 1));
                        vy0 vy0Var = (vy0) akdVar2.a;
                        vy0Var.N = uiVar;
                        vy0Var.show();
                        vy0Var.o0(v02);
                        vy0Var.H(v02);
                    }
                    bg bgVar = new bg(a9aVar, zArr, (byte) 14);
                    vy0 vy0Var2 = (vy0) akdVar2.a;
                    vy0Var2.G0 = bgVar;
                    vy0Var2.show();
                    a9aVar.x = vy0Var2;
                    a9aVar.a(false);
                    break;
                }
                break;
            case 10:
                fba fbaVar = (fba) this.b;
                u71 u71Var = (u71) this.c;
                HashSet hashSet2 = fbaVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = fbaVar.P1.l;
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
                    u71Var.a(arrayList3);
                    fbaVar.dismiss();
                    break;
                }
                break;
            case 11:
                eba ebaVar = (eba) this.b;
                dba dbaVar = (dba) this.c;
                u6b u6bVar = ebaVar.c.P1;
                u6bVar.e = !u6bVar.e;
                dbaVar.run();
                u6bVar.k(true);
                break;
            case 12:
                iba ibaVar = (iba) this.b;
                qt7 qt7Var = (qt7) this.c;
                if (ibaVar.Q1.g() != 0) {
                    qt7Var.a(new ArrayList(ibaVar.R1.values()));
                    ibaVar.dismiss();
                    break;
                }
                break;
            case 13:
                fda fdaVar = (fda) this.b;
                to9 to9Var = (to9) this.c;
                o61 o61Var = fdaVar.l1;
                if (o61Var.e0 && !o61Var.R) {
                    bm.w1(fdaVar.i1);
                    o61Var.setLoading(true);
                    to9Var.a(fdaVar.u1);
                    break;
                }
                break;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder2 = (AlertDialog$Builder) this.c;
                sessionsActivity.getClass();
                alertDialog$Builder2.a.J0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? rv7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                dka dkaVar = sessionsActivity.a;
                if (dkaVar != null) {
                    dkaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new eh2(b2));
                break;
            case 15:
                bva bvaVar = (bva) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        bvaVar.W(s7Var.getFilter());
                        break;
                    }
                }
                break;
            case 16:
                lya lyaVar = (lya) this.b;
                kya kyaVar = (kya) this.c;
                String str3 = kyaVar.a;
                if (kyaVar.m0) {
                    if (DictationAsr.B()) {
                        DictationAsr.q0(str3);
                    } else {
                        DictationAsr.s0(str3, !DictationAsr.F(str3));
                    }
                } else if (!kyaVar.o0) {
                    if (kyaVar.n0) {
                        DictationAsr.U(str3);
                        if (DictationAsr.B()) {
                            DictationAsr.q0(str3);
                        } else {
                            DictationAsr.s0(str3, true);
                        }
                    } else {
                        DictationAsr.v(kyaVar.I, str3);
                    }
                }
                kyaVar.f();
                lyaVar.k0();
                break;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(j9b.L0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 18:
                x0b x0bVar = (x0b) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                r0b r0bVar = x0bVar.f2;
                int i5 = x0bVar.q2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        t0b t0bVar2 = new t0b(r0bVar.getUpgradeBackdropAttribute(), r0bVar.getUpgradePatternAttribute(), r0bVar.getUpgradeImageViewAttribute());
                        x0bVar.k2 = t0bVar2;
                        r0bVar.setPreviewAttributes(t0bVar2);
                        x0bVar.W0(2);
                        break;
                    }
                } else {
                    r0bVar.setPreviewingAttributes(arrayList5);
                    x0bVar.W0(1);
                    break;
                }
                break;
            case 19:
                s0b s0bVar = (s0b) this.b;
                t0b t0bVar3 = (t0b) this.c;
                x0b x0bVar2 = s0bVar.Q;
                int i6 = x0bVar2.q2;
                r0b r0bVar2 = x0bVar2.f2;
                if (i6 == 1) {
                    x0bVar2.k2 = new t0b(r0bVar2.getUpgradeBackdropAttribute(), r0bVar2.getUpgradePatternAttribute(), r0bVar2.getUpgradeImageViewAttribute());
                    x0bVar2.W0(2);
                }
                int i7 = x0bVar2.a2.s;
                t0b t0bVar4 = x0bVar2.k2;
                if (t0bVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = t0bVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = t0bVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = t0bVar4.b;
                    if (i7 == 1) {
                        t0bVar = new t0b(t0bVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        t0bVar = new t0b(stargiftattributebackdrop, t0bVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        t0bVar = new t0b(stargiftattributebackdrop, stargiftattributepattern, t0bVar3.c);
                    }
                }
                x0bVar2.k2 = t0bVar;
                r0bVar2.setPreviewAttributes(t0bVar);
                x0bVar2.Y0();
                break;
            case 20:
                ((s4b) this.b).q2((CharSequence) this.c);
                break;
            case 21:
                s4b s4bVar = (s4b) this.b;
                dj2 dj2Var = (dj2) this.c;
                boolean z = !s4bVar.v3;
                s4bVar.v3 = z;
                dj2Var.c(z, true);
                break;
            case 22:
                v11.w(((s4b) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                break;
            case 23:
                v11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 24:
                xab xabVar = (xab) this.b;
                pbb pbbVar = (pbb) this.c;
                sbb sbbVar = xabVar.e0;
                sbbVar.getOrCreateStoryViewer().G(sbbVar.getParentActivity(), pbbVar.b(), sbbVar.D0, jgb.a(sbbVar.T));
                break;
            case 25:
                bbb bbbVar = (bbb) this.b;
                eb6 eb6Var = (eb6) this.c;
                int i8 = bbbVar.c;
                cbb cbbVar = bbbVar.d;
                po4 po4Var = bbbVar.a;
                if (po4Var.c) {
                    ArrayList arrayList6 = cbbVar.n;
                    xg0 xg0Var = cbbVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            b2 = 1;
                        } else if (i9 == i8 || !((bbb) arrayList6.get(i9)).a.c || !((bbb) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    cbbVar.f();
                    if (b2 == 0) {
                        po4Var.setChecked(!po4Var.b);
                        eb6Var.n = po4Var.b;
                        cbbVar.b.z();
                        if (cbbVar.r.c > 0 && i8 < xg0Var.d.size()) {
                            ((eb6) xg0Var.d.get(i8)).n = po4Var.b;
                            xg0Var.z();
                            break;
                        }
                    } else {
                        bm.C3(po4Var);
                        break;
                    }
                }
                break;
            case 26:
                idb idbVar = (idb) this.b;
                u62 u62Var = (u62) this.c;
                fdb[] fdbVarArr = idbVar.I;
                if (fdbVarArr != null && fdbVarArr.length != 0 && idbVar.J != null && (j = idbVar.j(idbVar.o0, idbVar.p0)) != null) {
                    u62Var.a(j);
                    break;
                }
                break;
            case 27:
                leb lebVar = (leb) this.b;
                ucb ucbVar = (ucb) this.c;
                iz2.e().l(lebVar.r.c2);
                iz2.e().n(ucbVar);
                break;
            case 28:
                sib sibVar = (sib) this.b;
                seb sebVar = (seb) this.c;
                zw3 zw3Var = sibVar.P1;
                try {
                    charSequence = ((ClipboardManager) sibVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(sibVar.getContext());
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
                if (charSequence != null) {
                    zw3Var.d.setText(charSequence.toString());
                    yw3 yw3Var = zw3Var.d;
                    yw3Var.setSelection(0, yw3Var.getText().length());
                }
                sebVar.run();
                break;
            default:
                ulb ulbVar = (ulb) this.b;
                new ejb((Activity) this.c, ulbVar.c, true, ulbVar.y0, new ekb(ulbVar, (byte) 21), ulbVar.a).show();
                break;
        }
    }
}
