// default package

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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gx8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object[] objArr;
        String str;
        xhd xhdVar;
        TL_stars.SavedStarGift savedStarGift;
        pbb j;
        byte b = 2;
        xhd xhdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        gza gzaVar = null;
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
                of2 of2Var = new of2(j2, j3, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
                of2Var.Y0 = new cy8(profileActivity2, chat, of2Var);
                profileActivity2.presentFragment(of2Var);
                break;
            case 2:
                c59 c59Var = (c59) this.b;
                e64 e64Var = (e64) this.c;
                if (c59Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, c59Var.getValue());
                    pi6 pi6Var = (pi6) e64Var.b;
                    TLRPC.User user = (TLRPC.User) e64Var.c;
                    if (pi6Var.getLocationController().h(pi6Var.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pi6Var.getParentActivity());
                        alertDialog$Builder.a.S = jh6.M0(2131745103, null);
                        alertDialog$Builder.a.U = jh6.M0(2131745104, null);
                        alertDialog$Builder.j(jh6.M0(2131745105, null), new vf((Object) pi6Var, (Object) user, max, (byte) 8));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        pi6Var.showDialog(alertDialog$Builder.a);
                        objArr = false;
                    } else {
                        pi6Var.O.M = true;
                        pi6Var.c.setImageResource(R.drawable.msg_location_alert2);
                        pi6Var.s0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        pi6Var.getLocationController().o(max, pi6Var.m0, true);
                        objArr = true;
                    }
                    if (objArr != false) {
                        c59Var.a();
                        break;
                    }
                }
                break;
            case 3:
                p59 p59Var = (p59) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = p59Var.a[0].getText().toString();
                String obj2 = p59Var.a[3].getText().toString();
                String obj3 = p59Var.a[2].getText().toString();
                String obj4 = p59Var.a[1].getText().toString();
                String obj5 = p59Var.a[4].getText().toString();
                try {
                    if (p59Var.w != 3) {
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
                        if (p59Var.w == 2) {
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
                            p59Var.c0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        ec6 a = k59.a();
                        a.o(p59Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        p59Var.c0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 4:
                k69 k69Var = (k69) this.b;
                Context context2 = (Context) this.c;
                Uri C0 = am.C0(k69Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        am.X(context2).startActivityForResult(Intent.createChooser(intent, k69Var.k0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, jh6.M0(2131745108, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 6:
                fd9 fd9Var = (fd9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = fd9Var.O1;
                if (!arrayList.isEmpty()) {
                    l65 l65Var = fd9Var.R1;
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
                            hashSet.add(Long.valueOf(fi3.n(tL_myBoost.peer)));
                        }
                        xo0.a(chat2.id, arrayList2, new tv0((Object) fd9Var, (Object) chat2, (Object) arrayList2, (Object) hashSet, (byte) 18), new vn7(fd9Var, (byte) 26));
                        break;
                    }
                }
                break;
            case 7:
                al9 al9Var = (al9) this.b;
                zk9 zk9Var = (zk9) this.c;
                uz5 I = uz5.I(al9Var.c, al9Var.H0, al9Var.R1);
                I.b(R.drawable.menu_sort_value, jh6.M0(2131745794, null), new wk9(zk9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, jh6.M0(2131745798, null), new wk9(zk9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, jh6.M0(2131745796, null), new wk9(zk9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, am.M(-8.0f));
                I.c0();
                break;
            case 8:
                ((ko9) this.b).l0((Context) this.c, view);
                break;
            case 9:
                t7a t7aVar = (t7a) this.b;
                Context context4 = (Context) this.c;
                if (t7aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    n4a n4aVar = new n4a(t7aVar, zArr, b);
                    Pattern pattern = ck.a;
                    if (context4 != null) {
                        int x0 = jwb.x0(null, jwb.j5, false);
                        int x02 = jwb.x0(null, jwb.h5, false);
                        jwb.x0(null, jwb.yj, false);
                        jwb.x0(null, jwb.Cj, false);
                        jwb.x0(null, jwb.E8, false);
                        jwb.x0(null, jwb.G8, false);
                        jwb.x0(null, jwb.i6, false);
                        int x03 = jwb.x0(null, jwb.Hi, false);
                        int x04 = jwb.x0(null, jwb.Di, false);
                        int x05 = jwb.x0(null, jwb.Fi, false);
                        xhd xhdVar3 = new xhd(context4, null);
                        ((vy0) xhdVar3.a).u0 = false;
                        ox7 ox7Var = new ox7(context4, null);
                        ox7Var.setTextColor(x0);
                        ox7Var.setTextOffset(am.M(10.0f));
                        ox7Var.setItemCount(5);
                        hj hjVar = new hj(context4, null);
                        hjVar.setItemCount(5);
                        hjVar.setTextColor(x0);
                        hjVar.setTextOffset(-am.M(10.0f));
                        ij ijVar = new ij(context4, null);
                        ijVar.setItemCount(5);
                        ijVar.setTextColor(x0);
                        ijVar.setTextOffset(-am.M(34.0f));
                        ti tiVar = new ti(context4, ox7Var, hjVar, ijVar, (byte) 4);
                        tiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        tiVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(jh6.M0(2131745176, null));
                        textView.setTextColor(x0);
                        ku2.s(textView, 1, 20.0f);
                        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new r8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        tiVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        zb zbVar = new zb(context4, (byte) 4);
                        linearLayout.addView(ox7Var, b1f.l(0.5f, 0, ru7.s4));
                        ox7Var.setMinValue(0);
                        ox7Var.setMaxValue(365);
                        ox7Var.setWrapSelectorWheel(false);
                        ox7Var.setFormatter(new ug((byte) 4));
                        bf bfVar = new bf((Object) ox7Var, (Object) hjVar, (Object) ijVar, (byte) 2);
                        ox7Var.setOnValueChangedListener(bfVar);
                        hjVar.setMinValue(0);
                        hjVar.setMaxValue(23);
                        linearLayout.addView(hjVar, b1f.l(0.2f, 0, ru7.s4));
                        hjVar.setFormatter(new ug((byte) 5));
                        hjVar.setOnValueChangedListener(bfVar);
                        ijVar.setMinValue(0);
                        ijVar.setMaxValue(59);
                        ijVar.setValue(0);
                        ijVar.setFormatter(new ug((byte) 6));
                        linearLayout.addView(ijVar, b1f.l(0.3f, 0, ru7.s4));
                        ijVar.setOnValueChangedListener(bfVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            xhdVar = xhdVar3;
                        } else {
                            long j4 = currentTimeMillis * 1000;
                            xhdVar = xhdVar3;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                ijVar.setValue(calendar.get(12));
                                hjVar.setValue(calendar.get(11));
                                ox7Var.setValue(timeInMillis);
                            }
                        }
                        ck.g(null, null, 0L, 0L, 0, ox7Var, hjVar, ijVar);
                        zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                        zbVar.setGravity(17);
                        zbVar.setTextColor(x03);
                        zbVar.setTextSize(1, 14.0f);
                        zbVar.setTypeface(am.o());
                        int M = am.M(8.0f);
                        zbVar.setBackgroundDrawable(jwb.i0(M, M, M, M, x04, x05, x05));
                        zbVar.setText(jh6.M0(2131745178, null));
                        tiVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
                        xhd xhdVar4 = xhdVar;
                        xhdVar2 = xhdVar4;
                        zbVar.setOnClickListener(new qg(ox7Var, hjVar, ijVar, calendar, n4aVar, xhdVar4, (byte) 1));
                        vy0 vy0Var = (vy0) xhdVar2.a;
                        vy0Var.N = tiVar;
                        vy0Var.show();
                        vy0Var.o0(x02);
                        vy0Var.G(x02);
                    }
                    ag agVar = new ag(t7aVar, zArr, (byte) 14);
                    vy0 vy0Var2 = (vy0) xhdVar2.a;
                    vy0Var2.G0 = agVar;
                    vy0Var2.show();
                    t7aVar.x = vy0Var2;
                    t7aVar.a(false);
                    break;
                }
                break;
            case 10:
                x9a x9aVar = (x9a) this.b;
                r71 r71Var = (r71) this.c;
                HashSet hashSet2 = x9aVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = x9aVar.P1.l;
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
                    x9aVar.dismiss();
                    break;
                }
                break;
            case 11:
                w9a w9aVar = (w9a) this.b;
                v9a v9aVar = (v9a) this.c;
                f5b f5bVar = w9aVar.c.P1;
                f5bVar.e = !f5bVar.e;
                v9aVar.run();
                f5bVar.k(true);
                break;
            case 12:
                aaa aaaVar = (aaa) this.b;
                qs7 qs7Var = (qs7) this.c;
                if (aaaVar.Q1.g() != 0) {
                    qs7Var.a(new ArrayList(aaaVar.R1.values()));
                    aaaVar.dismiss();
                    break;
                }
                break;
            case 13:
                yba ybaVar = (yba) this.b;
                yn9 yn9Var = (yn9) this.c;
                l61 l61Var = ybaVar.l1;
                if (l61Var.e0 && !l61Var.R) {
                    am.w1(ybaVar.i1);
                    l61Var.setLoading(true);
                    yn9Var.a(ybaVar.u1);
                    break;
                }
                break;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder2 = (AlertDialog$Builder) this.c;
                sessionsActivity.getClass();
                alertDialog$Builder2.a.J0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? ru7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                qia qiaVar = sessionsActivity.a;
                if (qiaVar != null) {
                    qiaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new vg2(b2));
                break;
            case 15:
                qta qtaVar = (qta) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        qtaVar.X(s7Var.getFilter());
                        break;
                    }
                }
                break;
            case 16:
                zwa zwaVar = (zwa) this.b;
                ywa ywaVar = (ywa) this.c;
                String str3 = ywaVar.a;
                if (ywaVar.b0) {
                    if (DictationAsr.A()) {
                        DictationAsr.m0(str3);
                    } else {
                        DictationAsr.o0(str3, !DictationAsr.E(str3));
                    }
                } else if (!ywaVar.d0) {
                    if (ywaVar.c0) {
                        DictationAsr.R(str3);
                        if (DictationAsr.A()) {
                            DictationAsr.m0(str3);
                        } else {
                            DictationAsr.o0(str3, true);
                        }
                    } else {
                        DictationAsr.u(ywaVar.h, str3);
                    }
                }
                ywaVar.e();
                zwaVar.j0();
                break;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(t7b.L0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 18:
                kza kzaVar = (kza) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                eza ezaVar = kzaVar.f2;
                int i5 = kzaVar.q2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        gza gzaVar2 = new gza(ezaVar.getUpgradeBackdropAttribute(), ezaVar.getUpgradePatternAttribute(), ezaVar.getUpgradeImageViewAttribute());
                        kzaVar.k2 = gzaVar2;
                        ezaVar.setPreviewAttributes(gzaVar2);
                        kzaVar.W0(2);
                        break;
                    }
                } else {
                    ezaVar.setPreviewingAttributes(arrayList5);
                    kzaVar.W0(1);
                    break;
                }
                break;
            case 19:
                fza fzaVar = (fza) this.b;
                gza gzaVar3 = (gza) this.c;
                kza kzaVar2 = fzaVar.Q;
                int i6 = kzaVar2.q2;
                eza ezaVar2 = kzaVar2.f2;
                if (i6 == 1) {
                    kzaVar2.k2 = new gza(ezaVar2.getUpgradeBackdropAttribute(), ezaVar2.getUpgradePatternAttribute(), ezaVar2.getUpgradeImageViewAttribute());
                    kzaVar2.W0(2);
                }
                int i7 = kzaVar2.a2.s;
                gza gzaVar4 = kzaVar2.k2;
                if (gzaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = gzaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = gzaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = gzaVar4.b;
                    if (i7 == 1) {
                        gzaVar = new gza(gzaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        gzaVar = new gza(stargiftattributebackdrop, gzaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        gzaVar = new gza(stargiftattributebackdrop, stargiftattributepattern, gzaVar3.c);
                    }
                }
                kzaVar2.k2 = gzaVar;
                ezaVar2.setPreviewAttributes(gzaVar);
                kzaVar2.Y0();
                break;
            case 20:
                d3b d3bVar = (d3b) this.b;
                ri2 ri2Var = (ri2) this.c;
                boolean z = !d3bVar.v3;
                d3bVar.v3 = z;
                ri2Var.c(z, true);
                break;
            case 21:
                v11.w(((d3b) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                break;
            case 22:
                ((d3b) this.b).r2((CharSequence) this.c);
                break;
            case 23:
                b2b b2bVar = (b2b) this.b;
                ewb ewbVar = (ewb) this.c;
                if (b2bVar.F.getAlpha() >= 1.0f && !b2bVar.i0 && !b2bVar.k0 && b2bVar.e0 != null) {
                    new kza(b2bVar.getContext(), ewbVar, b2bVar.a0, b2bVar.d0, b2bVar.e0, true).show();
                    break;
                }
                break;
            case 24:
                v11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 25:
                h9b h9bVar = (h9b) this.b;
                z9b z9bVar = (z9b) this.c;
                cab cabVar = h9bVar.e0;
                cabVar.getOrCreateStoryViewer().G(cabVar.getParentActivity(), z9bVar.b(), cabVar.D0, ueb.a(cabVar.T));
                break;
            case 26:
                l9b l9bVar = (l9b) this.b;
                ga6 ga6Var = (ga6) this.c;
                int i8 = l9bVar.c;
                m9b m9bVar = l9bVar.d;
                zn4 zn4Var = l9bVar.a;
                if (zn4Var.c) {
                    ArrayList arrayList6 = m9bVar.n;
                    xg0 xg0Var = m9bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            b2 = 1;
                        } else if (i9 == i8 || !((l9b) arrayList6.get(i9)).a.c || !((l9b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    m9bVar.f();
                    if (b2 == 0) {
                        zn4Var.setChecked(!zn4Var.b);
                        ga6Var.n = zn4Var.b;
                        m9bVar.b.z();
                        if (m9bVar.r.c > 0 && i8 < xg0Var.d.size()) {
                            ((ga6) xg0Var.d.get(i8)).n = zn4Var.b;
                            xg0Var.z();
                            break;
                        }
                    } else {
                        am.C3(zn4Var);
                        break;
                    }
                }
                break;
            case 27:
                sbb sbbVar = (sbb) this.b;
                u62 u62Var = (u62) this.c;
                pbb[] pbbVarArr = sbbVar.I;
                if (pbbVarArr != null && pbbVarArr.length != 0 && sbbVar.J != null && (j = sbbVar.j(sbbVar.o0, sbbVar.p0)) != null) {
                    u62Var.a(j);
                    break;
                }
                break;
            case 28:
                wcb wcbVar = (wcb) this.b;
                ebb ebbVar = (ebb) this.c;
                vy2.e().l(wcbVar.r.c2);
                vy2.e().n(ebbVar);
                break;
            default:
                zgb zgbVar = (zgb) this.b;
                sdb sdbVar = (sdb) this.c;
                jw3 jw3Var = zgbVar.P1;
                try {
                    charSequence = ((ClipboardManager) zgbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(zgbVar.getContext());
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
                if (charSequence != null) {
                    jw3Var.d.setText(charSequence.toString());
                    iw3 iw3Var = jw3Var.d;
                    iw3Var.setSelection(0, iw3Var.getText().length());
                }
                sdbVar.run();
                break;
        }
    }
}
