// default package

import android.content.ActivityNotFoundException;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class px8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ px8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object[] objArr;
        String str;
        boolean z;
        oo6 oo6Var;
        TL_stars.SavedStarGift savedStarGift;
        tbb j;
        oo6 oo6Var2 = null;
        r12 = null;
        mza mzaVar = null;
        byte b = 0;
        byte b2 = 1;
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
                pf2 pf2Var = new pf2(j2, j3, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
                pf2Var.Y0 = new ly8(profileActivity2, chat, pf2Var);
                profileActivity2.presentFragment(pf2Var);
                break;
            case 2:
                m59 m59Var = (m59) this.b;
                g64 g64Var = (g64) this.c;
                if (m59Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, m59Var.getValue());
                    qi6 qi6Var = (qi6) g64Var.b;
                    TLRPC.User user = (TLRPC.User) g64Var.c;
                    if (qi6Var.getLocationController().h(qi6Var.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qi6Var.getParentActivity());
                        alertDialog$Builder.a.S = kh6.M0(2131745117, null);
                        alertDialog$Builder.a.U = kh6.M0(2131745118, null);
                        alertDialog$Builder.j(kh6.M0(2131745119, null), new wf((Object) qi6Var, (Object) user, max, (byte) 8));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        qi6Var.showDialog(alertDialog$Builder.a);
                        objArr = false;
                    } else {
                        qi6Var.O.M = true;
                        qi6Var.c.setImageResource(R.drawable.msg_location_alert2);
                        qi6Var.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        qi6Var.getLocationController().o(max, qi6Var.m0, true);
                        objArr = true;
                    }
                    if (objArr != false) {
                        m59Var.a();
                        break;
                    }
                }
                break;
            case 3:
                z59 z59Var = (z59) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = z59Var.a[0].getText().toString();
                String obj2 = z59Var.a[3].getText().toString();
                String obj3 = z59Var.a[2].getText().toString();
                String obj4 = z59Var.a[1].getText().toString();
                String obj5 = z59Var.a[4].getText().toString();
                try {
                    if (z59Var.w != 3) {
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
                        if (z59Var.w == 2) {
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
                            z59Var.b0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        fc6 a = u59.a();
                        a.o(z59Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        z59Var.b0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 4:
                u69 u69Var = (u69) this.b;
                Context context2 = (Context) this.c;
                Uri C0 = bm.C0(u69Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        bm.X(context2).startActivityForResult(Intent.createChooser(intent, u69Var.k0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, kh6.M0(2131745122, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 6:
                od9 od9Var = (od9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = od9Var.O1;
                if (!arrayList.isEmpty()) {
                    l65 l65Var = od9Var.R1;
                    if (!l65Var.R) {
                        l65Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(gi3.n(tL_myBoost.peer)));
                        }
                        wo0.a(chat2.id, arrayList2, new tv0((Object) od9Var, (Object) chat2, (Object) arrayList2, (Object) hashSet, (byte) 18), new io7(od9Var, (byte) 26));
                        break;
                    }
                }
                break;
            case 7:
                jl9 jl9Var = (jl9) this.b;
                mi2 mi2Var = (mi2) this.c;
                al9 al9Var = jl9Var.d;
                if (al9Var != null) {
                    if (al9Var.p()) {
                        z = true;
                        al9Var.v(true, true, true);
                    } else {
                        z = true;
                        al9Var.v(true, false, false);
                    }
                    mi2Var.a(al9Var.p(), z);
                    break;
                }
                break;
            case 8:
                il9 il9Var = (il9) this.b;
                hl9 hl9Var = (hl9) this.c;
                wz5 I = wz5.I(il9Var.c, il9Var.H0, il9Var.R1);
                I.b(R.drawable.menu_sort_value, kh6.M0(2131745802, null), new el9(hl9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, kh6.M0(2131745806, null), new el9(hl9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, kh6.M0(2131745804, null), new el9(hl9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, bm.M(-8.0f));
                I.c0();
                break;
            case 9:
                ((so9) this.b).k0((Context) this.c, view);
                break;
            case 10:
                a8a a8aVar = (a8a) this.b;
                Context context4 = (Context) this.c;
                if (a8aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    v7a v7aVar = new v7a(a8aVar, zArr, b2);
                    Pattern pattern = dk.a;
                    if (context4 != null) {
                        int x0 = nwb.x0(null, nwb.j5, false);
                        int x02 = nwb.x0(null, nwb.h5, false);
                        nwb.x0(null, nwb.yj, false);
                        nwb.x0(null, nwb.Cj, false);
                        nwb.x0(null, nwb.E8, false);
                        nwb.x0(null, nwb.G8, false);
                        nwb.x0(null, nwb.i6, false);
                        int x03 = nwb.x0(null, nwb.Hi, false);
                        int x04 = nwb.x0(null, nwb.Di, false);
                        int x05 = nwb.x0(null, nwb.Fi, false);
                        oo6 oo6Var3 = new oo6(context4, null);
                        ((vy0) oo6Var3.a).u0 = false;
                        by7 by7Var = new by7(context4, null);
                        by7Var.setTextColor(x0);
                        by7Var.setTextOffset(bm.M(10.0f));
                        by7Var.setItemCount(5);
                        ij ijVar = new ij(context4, null);
                        ijVar.setItemCount(5);
                        ijVar.setTextColor(x0);
                        ijVar.setTextOffset(-bm.M(10.0f));
                        jj jjVar = new jj(context4, null);
                        jjVar.setItemCount(5);
                        jjVar.setTextColor(x0);
                        jjVar.setTextOffset(-bm.M(34.0f));
                        ui uiVar = new ui(context4, by7Var, ijVar, jjVar, (byte) 4);
                        uiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        uiVar.addView(frameLayout, k1f.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(kh6.M0(2131745190, null));
                        textView.setTextColor(x0);
                        lu2.s(textView, 1, 20.0f);
                        frameLayout.addView(textView, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new r8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        uiVar.addView(linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context4, (byte) 4);
                        linearLayout.addView(by7Var, k1f.l(0.5f, 0, dv7.s4));
                        by7Var.setMinValue(0);
                        by7Var.setMaxValue(365);
                        by7Var.setWrapSelectorWheel(false);
                        by7Var.setFormatter(new vg((byte) 4));
                        cf cfVar = new cf((Object) by7Var, (Object) ijVar, (Object) jjVar, (byte) 2);
                        by7Var.setOnValueChangedListener(cfVar);
                        ijVar.setMinValue(0);
                        ijVar.setMaxValue(23);
                        linearLayout.addView(ijVar, k1f.l(0.2f, 0, dv7.s4));
                        ijVar.setFormatter(new vg((byte) 5));
                        ijVar.setOnValueChangedListener(cfVar);
                        jjVar.setMinValue(0);
                        jjVar.setMaxValue(59);
                        jjVar.setValue(0);
                        jjVar.setFormatter(new vg((byte) 6));
                        linearLayout.addView(jjVar, k1f.l(0.3f, 0, dv7.s4));
                        jjVar.setOnValueChangedListener(cfVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            oo6Var = oo6Var3;
                        } else {
                            long j4 = currentTimeMillis * 1000;
                            oo6Var = oo6Var3;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                jjVar.setValue(calendar.get(12));
                                ijVar.setValue(calendar.get(11));
                                by7Var.setValue(timeInMillis);
                            }
                        }
                        dk.g(null, null, 0L, 0L, 0, by7Var, ijVar, jjVar);
                        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(x03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(bm.o());
                        int M = bm.M(8.0f);
                        acVar.setBackgroundDrawable(nwb.i0(M, M, M, M, x04, x05, x05));
                        acVar.setText(kh6.M0(2131745192, null));
                        uiVar.addView(acVar, k1f.t(-1, 48, 83, 16, 15, 16, 16));
                        oo6 oo6Var4 = oo6Var;
                        oo6Var2 = oo6Var4;
                        acVar.setOnClickListener(new rg(by7Var, ijVar, jjVar, calendar, v7aVar, oo6Var4, (byte) 1));
                        vy0 vy0Var = (vy0) oo6Var2.a;
                        vy0Var.N = uiVar;
                        vy0Var.show();
                        vy0Var.o0(x02);
                        vy0Var.H(x02);
                    }
                    bg bgVar = new bg(a8aVar, zArr, (byte) 14);
                    vy0 vy0Var2 = (vy0) oo6Var2.a;
                    vy0Var2.G0 = bgVar;
                    vy0Var2.show();
                    a8aVar.x = vy0Var2;
                    a8aVar.a(false);
                    break;
                }
                break;
            case 11:
                faa faaVar = (faa) this.b;
                r71 r71Var = (r71) this.c;
                HashSet hashSet2 = faaVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = faaVar.P1.l;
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
                    r71Var.a(arrayList3);
                    faaVar.dismiss();
                    break;
                }
                break;
            case 12:
                eaa eaaVar = (eaa) this.b;
                daa daaVar = (daa) this.c;
                j5b j5bVar = eaaVar.c.P1;
                j5bVar.e = !j5bVar.e;
                daaVar.run();
                j5bVar.k(true);
                break;
            case 13:
                iaa iaaVar = (iaa) this.b;
                dt7 dt7Var = (dt7) this.c;
                if (iaaVar.Q1.g() != 0) {
                    dt7Var.a(new ArrayList(iaaVar.R1.values()));
                    iaaVar.dismiss();
                    break;
                }
                break;
            case 14:
                fca fcaVar = (fca) this.b;
                jp9 jp9Var = (jp9) this.c;
                l61 l61Var = fcaVar.l1;
                if (l61Var.e0 && !l61Var.R) {
                    bm.w1(fcaVar.i1);
                    l61Var.setLoading(true);
                    jp9Var.a(fcaVar.u1);
                    break;
                }
                break;
            case 15:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder2 = (AlertDialog$Builder) this.c;
                sessionsActivity.getClass();
                alertDialog$Builder2.a.J0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? dv7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                xia xiaVar = sessionsActivity.a;
                if (xiaVar != null) {
                    xiaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new wg2(b));
                break;
            case 16:
                xta xtaVar = (xta) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        xtaVar.X(s7Var.getFilter());
                        break;
                    }
                }
                break;
            case 17:
                fxa fxaVar = (fxa) this.b;
                exa exaVar = (exa) this.c;
                String str3 = exaVar.a;
                if (exaVar.b0) {
                    if (DictationAsr.A()) {
                        DictationAsr.m0(str3);
                    } else {
                        DictationAsr.o0(str3, !DictationAsr.E(str3));
                    }
                } else if (!exaVar.d0) {
                    if (exaVar.c0) {
                        DictationAsr.R(str3);
                        if (DictationAsr.A()) {
                            DictationAsr.m0(str3);
                        } else {
                            DictationAsr.o0(str3, true);
                        }
                    } else {
                        DictationAsr.u(exaVar.h, str3);
                    }
                }
                exaVar.e();
                fxaVar.i0();
                break;
            case 18:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(y7b.K0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 19:
                qza qzaVar = (qza) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                kza kzaVar = qzaVar.f2;
                int i5 = qzaVar.q2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        mza mzaVar2 = new mza(kzaVar.getUpgradeBackdropAttribute(), kzaVar.getUpgradePatternAttribute(), kzaVar.getUpgradeImageViewAttribute());
                        qzaVar.k2 = mzaVar2;
                        kzaVar.setPreviewAttributes(mzaVar2);
                        qzaVar.W0(2);
                        break;
                    }
                } else {
                    kzaVar.setPreviewingAttributes(arrayList5);
                    qzaVar.W0(1);
                    break;
                }
                break;
            case 20:
                lza lzaVar = (lza) this.b;
                mza mzaVar3 = (mza) this.c;
                qza qzaVar2 = lzaVar.Q;
                int i6 = qzaVar2.q2;
                kza kzaVar2 = qzaVar2.f2;
                if (i6 == 1) {
                    qzaVar2.k2 = new mza(kzaVar2.getUpgradeBackdropAttribute(), kzaVar2.getUpgradePatternAttribute(), kzaVar2.getUpgradeImageViewAttribute());
                    qzaVar2.W0(2);
                }
                int i7 = qzaVar2.a2.s;
                mza mzaVar4 = qzaVar2.k2;
                if (mzaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = mzaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = mzaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = mzaVar4.b;
                    if (i7 == 1) {
                        mzaVar = new mza(mzaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        mzaVar = new mza(stargiftattributebackdrop, mzaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        mzaVar = new mza(stargiftattributebackdrop, stargiftattributepattern, mzaVar3.c);
                    }
                }
                qzaVar2.k2 = mzaVar;
                kzaVar2.setPreviewAttributes(mzaVar);
                qzaVar2.Y0();
                break;
            case 21:
                h3b h3bVar = (h3b) this.b;
                ri2 ri2Var = (ri2) this.c;
                boolean z2 = !h3bVar.s3;
                h3bVar.s3 = z2;
                ri2Var.c(z2, true);
                break;
            case 22:
                v11.w(((h3b) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                break;
            case 23:
                ((h3b) this.b).p2((CharSequence) this.c);
                break;
            case 24:
                g2b g2bVar = (g2b) this.b;
                iwb iwbVar = (iwb) this.c;
                if (g2bVar.F.getAlpha() >= 1.0f && !g2bVar.i0 && !g2bVar.k0 && g2bVar.e0 != null) {
                    new qza(g2bVar.getContext(), iwbVar, g2bVar.a0, g2bVar.d0, g2bVar.e0, true).show();
                    break;
                }
                break;
            case 25:
                v11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 26:
                m9b m9bVar = (m9b) this.b;
                eab eabVar = (eab) this.c;
                hab habVar = m9bVar.e0;
                habVar.getOrCreateStoryViewer().G(habVar.getParentActivity(), eabVar.b(), habVar.D0, zeb.a(habVar.T));
                break;
            case 27:
                q9b q9bVar = (q9b) this.b;
                ia6 ia6Var = (ia6) this.c;
                int i8 = q9bVar.c;
                r9b r9bVar = q9bVar.d;
                ao4 ao4Var = q9bVar.a;
                if (ao4Var.c) {
                    ArrayList arrayList6 = r9bVar.n;
                    xg0 xg0Var = r9bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            b = 1;
                        } else if (i9 == i8 || !((q9b) arrayList6.get(i9)).a.c || !((q9b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    r9bVar.f();
                    if (b == 0) {
                        ao4Var.setChecked(!ao4Var.b);
                        ia6Var.n = ao4Var.b;
                        r9bVar.b.z();
                        if (r9bVar.r.c > 0 && i8 < xg0Var.d.size()) {
                            ((ia6) xg0Var.d.get(i8)).n = ao4Var.b;
                            xg0Var.z();
                            break;
                        }
                    } else {
                        bm.C3(ao4Var);
                        break;
                    }
                }
                break;
            case 28:
                wbb wbbVar = (wbb) this.b;
                x62 x62Var = (x62) this.c;
                tbb[] tbbVarArr = wbbVar.I;
                if (tbbVarArr != null && tbbVarArr.length != 0 && wbbVar.J != null && (j = wbbVar.j(wbbVar.o0, wbbVar.p0)) != null) {
                    x62Var.a(j);
                    break;
                }
                break;
            default:
                bdb bdbVar = (bdb) this.b;
                ibb ibbVar = (ibb) this.c;
                yy2.e().l(bdbVar.r.c2);
                yy2.e().n(ibbVar);
                break;
        }
    }
}
