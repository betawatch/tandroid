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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o59 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o59(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object[] objArr;
        String str;
        fha fhaVar;
        boolean[] zArr;
        xef xefVar;
        TL_stars.SavedStarGift savedStarGift;
        slb j;
        xef xefVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        f9b f9bVar = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF = ProfileActivity.o7;
                p51.e();
                f31.u(profileActivity.getParentActivity(), tL_collectibleInfo.url);
                break;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.o7;
                long j2 = profileActivity2.h1;
                long j3 = profileActivity2.H1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity2.K2;
                th2 th2Var = new th2(j2, j3, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
                th2Var.b1 = new m69(profileActivity2, chat, th2Var);
                profileActivity2.presentFragment(th2Var);
                break;
            case 2:
                qd9 qd9Var = (qd9) this.b;
                i04 i04Var = (i04) this.c;
                if (qd9Var.N.getTag() == null) {
                    int max = (int) Math.max(1.0f, qd9Var.getValue());
                    vp6 vp6Var = (vp6) i04Var.b;
                    TLRPC.User user = (TLRPC.User) i04Var.c;
                    if (vp6Var.getLocationController().h(vp6Var.p0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vp6Var.getParentActivity());
                        alertDialog$Builder.a.V = oo6.M0(2131745009, null);
                        alertDialog$Builder.a.X = oo6.M0(2131745010, null);
                        alertDialog$Builder.j(oo6.M0(2131745011, null), new wg((Object) vp6Var, (Object) user, max, (byte) 8));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        vp6Var.showDialog(alertDialog$Builder.a);
                        objArr = false;
                    } else {
                        vp6Var.R.P = true;
                        vp6Var.c.setImageResource(R.drawable.msg_location_alert2);
                        vp6Var.z0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        vp6Var.getLocationController().o(max, vp6Var.p0, true);
                        objArr = true;
                    }
                    if (objArr != false) {
                        qd9Var.a();
                        break;
                    }
                }
                break;
            case 3:
                de9 de9Var = (de9) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = de9Var.a[0].getText().toString();
                String obj2 = de9Var.a[3].getText().toString();
                String obj3 = de9Var.a[2].getText().toString();
                String obj4 = de9Var.a[1].getText().toString();
                String obj5 = de9Var.a[4].getText().toString();
                try {
                    if (de9Var.w != 3) {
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
                        if (de9Var.w == 2) {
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
                            de9Var.j0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        kj6 a = yd9.a();
                        a.o(de9Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        de9Var.j0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 4:
                ze9 ze9Var = (ze9) this.b;
                Context context2 = (Context) this.c;
                Uri D0 = an.D0(ze9Var.k1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (D0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", D0);
                    try {
                        an.X(context2).startActivityForResult(Intent.createChooser(intent, ze9Var.n0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, oo6.M0(2131745014, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 6:
                xl9 xl9Var = (xl9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = xl9Var.R1;
                if (!arrayList.isEmpty()) {
                    wc5 wc5Var = xl9Var.U1;
                    if (!wc5Var.U) {
                        wc5Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(cm3.n(tL_myBoost.peer)));
                        }
                        jq0.a(chat2.id, arrayList2, new bx0((Object) xl9Var, (Object) chat2, (Object) arrayList2, (Object) hashSet, (byte) 18), new sh7(xl9Var, (byte) 28));
                        break;
                    }
                }
                break;
            case 7:
                ut9 ut9Var = (ut9) this.b;
                tt9 tt9Var = (tt9) this.c;
                w66 I = w66.I(ut9Var.c, ut9Var.K0, ut9Var.U1);
                I.b(R.drawable.menu_sort_value, oo6.M0(2131745700, null), new ot9(tt9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, oo6.M0(2131745704, null), new ot9(tt9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, oo6.M0(2131745702, null), new ot9(tt9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, an.M(-8.0f));
                I.c0();
                break;
            case 8:
                ((fx9) this.b).s0((Context) this.c, view);
                break;
            case 9:
                fha fhaVar2 = (fha) this.b;
                Context context4 = (Context) this.c;
                if (fhaVar2.x == null) {
                    boolean[] zArr2 = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    m5a m5aVar = new m5a((Object) fhaVar2, (Object) zArr2, (byte) 6);
                    Pattern pattern = dl.a;
                    if (context4 == null) {
                        fhaVar = fhaVar2;
                        zArr = zArr2;
                    } else {
                        int v0 = fqd.v0(null, fqd.d5, false);
                        int v02 = fqd.v0(null, fqd.b5, false);
                        fqd.v0(null, fqd.sj, false);
                        fqd.v0(null, fqd.wj, false);
                        fqd.v0(null, fqd.y8, false);
                        fqd.v0(null, fqd.A8, false);
                        fqd.v0(null, fqd.c6, false);
                        int v03 = fqd.v0(null, fqd.Bi, false);
                        int v04 = fqd.v0(null, fqd.xi, false);
                        int v05 = fqd.v0(null, fqd.zi, false);
                        xef xefVar3 = new xef(context4, (bqd) null);
                        ((d01) xefVar3.b).x0 = false;
                        o58 o58Var = new o58(context4, null);
                        o58Var.setTextColor(v0);
                        o58Var.setTextOffset(an.M(10.0f));
                        o58Var.setItemCount(5);
                        ik ikVar = new ik(context4, null);
                        ikVar.setItemCount(5);
                        ikVar.setTextColor(v0);
                        ikVar.setTextOffset(-an.M(10.0f));
                        jk jkVar = new jk(context4, null);
                        jkVar.setItemCount(5);
                        jkVar.setTextColor(v0);
                        jkVar.setTextOffset(-an.M(34.0f));
                        uj ujVar = new uj(context4, o58Var, ikVar, jkVar, (byte) 4);
                        ujVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        ujVar.addView(frameLayout, hyg.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(oo6.M0(2131745082, null));
                        textView.setTextColor(v0);
                        rw2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, hyg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        ujVar.addView(linearLayout, hyg.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context4, (byte) 4);
                        linearLayout.addView(o58Var, hyg.l(0.5f, 0, q28.s4));
                        o58Var.setMinValue(0);
                        o58Var.setMaxValue(365);
                        o58Var.setWrapSelectorWheel(false);
                        o58Var.setFormatter(new vh((byte) 5));
                        dg dgVar = new dg((Object) o58Var, (Object) ikVar, (Object) jkVar, (byte) 2);
                        o58Var.setOnValueChangedListener(dgVar);
                        ikVar.setMinValue(0);
                        ikVar.setMaxValue(23);
                        linearLayout.addView(ikVar, hyg.l(0.2f, 0, q28.s4));
                        ikVar.setFormatter(new vh((byte) 6));
                        ikVar.setOnValueChangedListener(dgVar);
                        jkVar.setMinValue(0);
                        jkVar.setMaxValue(59);
                        jkVar.setValue(0);
                        jkVar.setFormatter(new vh((byte) 7));
                        linearLayout.addView(jkVar, hyg.l(0.3f, 0, q28.s4));
                        jkVar.setOnValueChangedListener(dgVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            fhaVar = fhaVar2;
                            zArr = zArr2;
                            xefVar = xefVar3;
                        } else {
                            xefVar = xefVar3;
                            long j4 = currentTimeMillis * 1000;
                            fhaVar = fhaVar2;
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
                                o58Var.setValue(timeInMillis);
                            }
                        }
                        dl.g(null, null, 0L, 0L, 0, o58Var, ikVar, jkVar);
                        acVar.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(an.o());
                        int M = an.M(8.0f);
                        acVar.setBackgroundDrawable(fqd.h0(M, M, M, M, v04, v05, v05));
                        acVar.setText(oo6.M0(2131745084, null));
                        ujVar.addView(acVar, hyg.t(-1, 48, 83, 16, 15, 16, 16));
                        xef xefVar4 = xefVar;
                        xefVar2 = xefVar4;
                        acVar.setOnClickListener(new rh(o58Var, ikVar, jkVar, calendar, m5aVar, xefVar4, (byte) 1));
                        d01 d01Var = (d01) xefVar2.b;
                        d01Var.Q = ujVar;
                        d01Var.show();
                        d01Var.p0(v02);
                        d01Var.E(v02);
                    }
                    bh bhVar = new bh(fhaVar, zArr, (byte) 14);
                    d01 d01Var2 = (d01) xefVar2.b;
                    d01Var2.J0 = bhVar;
                    d01Var2.show();
                    fhaVar.x = d01Var2;
                    fhaVar.a(false);
                    break;
                }
                break;
            case 10:
                lja ljaVar = (lja) this.b;
                e91 e91Var = (e91) this.c;
                HashSet hashSet2 = ljaVar.T1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = ljaVar.S1.l;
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
                    e91Var.a(arrayList3);
                    ljaVar.dismiss();
                    break;
                }
                break;
            case 11:
                kja kjaVar = (kja) this.b;
                jja jjaVar = (jja) this.c;
                kfb kfbVar = kjaVar.c.S1;
                kfbVar.e = !kfbVar.e;
                jjaVar.run();
                kfbVar.k(true);
                break;
            case 12:
                oja ojaVar = (oja) this.b;
                o08 o08Var = (o08) this.c;
                if (ojaVar.T1.g() != 0) {
                    o08Var.a(new ArrayList(ojaVar.U1.values()));
                    ojaVar.dismiss();
                    break;
                }
                break;
            case 13:
                mla mlaVar = (mla) this.b;
                qt9 qt9Var = (qt9) this.c;
                y71 y71Var = mlaVar.o1;
                if (y71Var.h0 && !y71Var.U) {
                    an.x1(mlaVar.l1);
                    y71Var.setLoading(true);
                    qt9Var.a(mlaVar.x1);
                    break;
                }
                break;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder2 = (AlertDialog$Builder) this.c;
                sessionsActivity.getClass();
                alertDialog$Builder2.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? q28.M2 : num.intValue() == 3 ? 365 : 0;
                ysc yscVar = new ysc();
                yscVar.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                msa msaVar = sessionsActivity.a;
                if (msaVar != null) {
                    msaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(yscVar, new bj2(b));
                break;
            case 15:
                o3b o3bVar = (o3b) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        o3bVar.X(s7Var.getFilter());
                        break;
                    }
                }
                break;
            case 16:
                a7b a7bVar = (a7b) this.b;
                z6b z6bVar = (z6b) this.c;
                String str3 = z6bVar.a;
                if (z6bVar.p0) {
                    if (DictationAsr.M()) {
                        DictationAsr.C0(str3);
                    } else {
                        DictationAsr.E0(str3, !DictationAsr.Q(str3));
                    }
                } else if (!z6bVar.r0) {
                    if (z6bVar.q0) {
                        DictationAsr.f0(str3);
                        if (DictationAsr.M()) {
                            DictationAsr.C0(str3);
                        } else {
                            DictationAsr.E0(str3, true);
                        }
                    } else {
                        DictationAsr.E(z6bVar.L, str3);
                    }
                }
                z6bVar.f();
                a7bVar.r0();
                break;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(xhb.S0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 18:
                j9b j9bVar = (j9b) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                d9b d9bVar = j9bVar.i2;
                int i5 = j9bVar.t2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        f9b f9bVar2 = new f9b(d9bVar.getUpgradeBackdropAttribute(), d9bVar.getUpgradePatternAttribute(), d9bVar.getUpgradeImageViewAttribute());
                        j9bVar.n2 = f9bVar2;
                        d9bVar.setPreviewAttributes(f9bVar2);
                        j9bVar.X0(2);
                        break;
                    }
                } else {
                    d9bVar.setPreviewingAttributes(arrayList5);
                    j9bVar.X0(1);
                    break;
                }
                break;
            case 19:
                e9b e9bVar = (e9b) this.b;
                f9b f9bVar3 = (f9b) this.c;
                j9b j9bVar2 = e9bVar.T;
                int i6 = j9bVar2.t2;
                d9b d9bVar2 = j9bVar2.i2;
                if (i6 == 1) {
                    j9bVar2.n2 = new f9b(d9bVar2.getUpgradeBackdropAttribute(), d9bVar2.getUpgradePatternAttribute(), d9bVar2.getUpgradeImageViewAttribute());
                    j9bVar2.X0(2);
                }
                int i7 = j9bVar2.d2.s;
                f9b f9bVar4 = j9bVar2.n2;
                if (f9bVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = f9bVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = f9bVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = f9bVar4.b;
                    if (i7 == 1) {
                        f9bVar = new f9b(f9bVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        f9bVar = new f9b(stargiftattributebackdrop, f9bVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        f9bVar = new f9b(stargiftattributebackdrop, stargiftattributepattern, f9bVar3.c);
                    }
                }
                j9bVar2.n2 = f9bVar;
                d9bVar2.setPreviewAttributes(f9bVar);
                j9bVar2.Z0();
                break;
            case 20:
                ((hdb) this.b).v2((CharSequence) this.c);
                break;
            case 21:
                hdb hdbVar = (hdb) this.b;
                zk2 zk2Var = (zk2) this.c;
                boolean z = !hdbVar.B3;
                hdbVar.B3 = z;
                zk2Var.c(z, true);
                break;
            case 22:
                f31.w(((hdb) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                break;
            case 23:
                f31.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 24:
                ljb ljbVar = (ljb) this.b;
                dkb dkbVar = (dkb) this.c;
                fkb fkbVar = ljbVar.h0;
                fkbVar.getOrCreateStoryViewer().G(fkbVar.getParentActivity(), dkbVar.b(), fkbVar.G0, vob.a(fkbVar.W));
                break;
            case 25:
                pjb pjbVar = (pjb) this.b;
                lh6 lh6Var = (lh6) this.c;
                int i8 = pjbVar.c;
                qjb qjbVar = pjbVar.d;
                gt4 gt4Var = pjbVar.a;
                if (gt4Var.c) {
                    ArrayList arrayList6 = qjbVar.n;
                    gi0 gi0Var = qjbVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            b = 1;
                        } else if (i9 == i8 || !((pjb) arrayList6.get(i9)).a.c || !((pjb) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    qjbVar.f();
                    if (b == 0) {
                        gt4Var.setChecked(!gt4Var.b);
                        lh6Var.n = gt4Var.b;
                        qjbVar.b.z();
                        if (qjbVar.r.c > 0 && i8 < gi0Var.d.size()) {
                            ((lh6) gi0Var.d.get(i8)).n = gt4Var.b;
                            gi0Var.z();
                            break;
                        }
                    } else {
                        an.E3(gt4Var);
                        break;
                    }
                }
                break;
            case 26:
                vlb vlbVar = (vlb) this.b;
                l82 l82Var = (l82) this.c;
                slb[] slbVarArr = vlbVar.L;
                if (slbVarArr != null && slbVarArr.length != 0 && vlbVar.M != null && (j = vlbVar.j(vlbVar.r0, vlbVar.s0)) != null) {
                    l82Var.a(j);
                    break;
                }
                break;
            case 27:
                ymb ymbVar = (ymb) this.b;
                glb glbVar = (glb) this.c;
                g13.e().l(ymbVar.r.f2);
                g13.e().n(glbVar);
                break;
            case 28:
                lrb lrbVar = (lrb) this.b;
                yob yobVar = (yob) this.c;
                p04 p04Var = lrbVar.S1;
                try {
                    charSequence = ((ClipboardManager) lrbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(lrbVar.getContext());
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
                if (charSequence != null) {
                    p04Var.d.setText(charSequence.toString());
                    o04 o04Var = p04Var.d;
                    o04Var.setSelection(0, o04Var.getText().length());
                }
                yobVar.run();
                break;
            default:
                nub nubVar = (nub) this.b;
                new xrb((Activity) this.c, nubVar.c, true, nubVar.B0, new wsb(nubVar, (byte) 21), nubVar.a).show();
                break;
        }
    }
}
