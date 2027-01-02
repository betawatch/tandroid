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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pr8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pr8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object[] objArr;
        String str;
        vz9 vz9Var;
        nj njVar;
        t25 t25Var;
        btc btcVar;
        b1b j;
        byte b = 2;
        t25 t25Var2 = null;
        CharSequence charSequence = null;
        r13 = null;
        ipa ipaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                jlb jlbVar = (jlb) this.c;
                RectF rectF = ProfileActivity.o7;
                long j2 = profileActivity.h1;
                long j3 = profileActivity.H1;
                mlb mlbVar = jlbVar.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.K2;
                hd2 hd2Var = new hd2(j2, j3, null, mlbVar, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
                hd2Var.b1 = new lu6((Object) profileActivity, (Object) jlbVar, (Object) hd2Var, (byte) 10);
                profileActivity.presentFragment(hd2Var);
                break;
            case 1:
                ry8 ry8Var = (ry8) this.b;
                ju3 ju3Var = (ju3) this.c;
                if (ry8Var.N.getTag() == null) {
                    int max = (int) Math.max(1.0f, ry8Var.getValue());
                    qe6 qe6Var = (qe6) ju3Var.b;
                    w8d w8dVar = (w8d) ju3Var.c;
                    if (qe6Var.getLocationController().h(qe6Var.p0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qe6Var.getParentActivity());
                        alertDialog$Builder.a.V = md6.M0(2131744976, null);
                        alertDialog$Builder.a.X = md6.M0(2131744977, null);
                        alertDialog$Builder.j(md6.M0(2131744978, null), new xg((Object) qe6Var, (Object) w8dVar, max, (byte) 8));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        qe6Var.showDialog(alertDialog$Builder.a);
                        objArr = false;
                    } else {
                        qe6Var.R.P = true;
                        qe6Var.c.setImageResource(R.drawable.msg_location_alert2);
                        qe6Var.z0().k(0L, 24, Integer.valueOf(max), w8dVar, null, null);
                        qe6Var.getLocationController().o(max, qe6Var.p0, true);
                        objArr = true;
                    }
                    if (objArr != false) {
                        ry8Var.a();
                        break;
                    }
                }
                break;
            case 2:
                ez8 ez8Var = (ez8) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = ez8Var.a[0].getText().toString();
                String obj2 = ez8Var.a[3].getText().toString();
                String obj3 = ez8Var.a[2].getText().toString();
                String obj4 = ez8Var.a[1].getText().toString();
                String obj5 = ez8Var.a[4].getText().toString();
                try {
                    if (ez8Var.w != 3) {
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
                        if (ez8Var.w == 2) {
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
                            ez8Var.h0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        u76 a = zy8.a();
                        a.p(ez8Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        ez8Var.h0(context, a.d().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 3:
                a09 a09Var = (a09) this.b;
                Context context2 = (Context) this.c;
                Uri D0 = pm.D0(a09Var.k1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (D0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", D0);
                    try {
                        pm.X(context2).startActivityForResult(Intent.createChooser(intent, a09Var.n0.getText()), 500);
                        break;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                break;
            case 4:
                String str2 = (String) this.b;
                Context context3 = (Context) this.c;
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", str2);
                Intent createChooser = Intent.createChooser(intent2, md6.M0(2131744981, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 5:
                j69 j69Var = (j69) this.b;
                jlb jlbVar2 = (jlb) this.c;
                ArrayList arrayList = j69Var.R1;
                if (!arrayList.isEmpty()) {
                    e45 e45Var = j69Var.U1;
                    if (!e45Var.U) {
                        e45Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            vhc vhcVar = (vhc) obj6;
                            arrayList2.add(Integer.valueOf(vhcVar.slot));
                            hashSet.add(Long.valueOf(pth.n(vhcVar.peer)));
                        }
                        cp0.a(jlbVar2.id, arrayList2, new mv0((Object) j69Var, (Object) jlbVar2, (Object) arrayList2, (Object) hashSet, (byte) 18), new w57(j69Var, (byte) 28));
                        break;
                    }
                }
                break;
            case 6:
                yd9 yd9Var = (yd9) this.b;
                xd9 xd9Var = (xd9) this.c;
                uv5 I = uv5.I(yd9Var.c, yd9Var.K0, yd9Var.U1);
                I.b(R.drawable.menu_sort_value, md6.M0(2131745667, null), new td9(xd9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, md6.M0(2131745671, null), new td9(xd9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, md6.M0(2131745669, null), new td9(xd9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, pm.M(-8.0f));
                I.c0();
                break;
            case 7:
                ((ch9) this.b).s0((Context) this.c, view);
                break;
            case 8:
                vz9 vz9Var2 = (vz9) this.b;
                Context context4 = (Context) this.c;
                if (vz9Var2.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    qo9 qo9Var = new qo9((Object) vz9Var2, (Object) zArr, (byte) 6);
                    Pattern pattern = sk.a;
                    if (context4 == null) {
                        vz9Var = vz9Var2;
                    } else {
                        int v0 = eve.v0(null, eve.d5, false);
                        int v02 = eve.v0(null, eve.b5, false);
                        eve.v0(null, eve.sj, false);
                        eve.v0(null, eve.wj, false);
                        eve.v0(null, eve.y8, false);
                        eve.v0(null, eve.A8, false);
                        eve.v0(null, eve.c6, false);
                        int v03 = eve.v0(null, eve.Bi, false);
                        int v04 = eve.v0(null, eve.xi, false);
                        int v05 = eve.v0(null, eve.zi, false);
                        t25 t25Var3 = new t25(context4, null);
                        ((ny0) t25Var3.a).x0 = false;
                        gt7 gt7Var = new gt7(context4, null);
                        gt7Var.setTextColor(v0);
                        gt7Var.setTextOffset(pm.M(10.0f));
                        gt7Var.setItemCount(5);
                        ak akVar = new ak(context4, null);
                        akVar.setItemCount(5);
                        akVar.setTextColor(v0);
                        akVar.setTextOffset(-pm.M(10.0f));
                        bk bkVar = new bk(context4, null);
                        bkVar.setItemCount(5);
                        bkVar.setTextColor(v0);
                        bkVar.setTextOffset(-pm.M(34.0f));
                        nj njVar2 = new nj(context4, gt7Var, akVar, bkVar, (byte) 4);
                        njVar2.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        njVar2.addView(frameLayout, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(md6.M0(2131745049, null));
                        textView.setTextColor(v0);
                        sr2.s(textView, 1, 20.0f);
                        frameLayout.addView(textView, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        njVar2.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context4, (byte) 8);
                        linearLayout.addView(gt7Var, f2i.l(0.5f, 0, jq7.s4));
                        gt7Var.setMinValue(0);
                        gt7Var.setMaxValue(365);
                        gt7Var.setWrapSelectorWheel(false);
                        gt7Var.setFormatter(new wh((byte) 5));
                        eg egVar = new eg((Object) gt7Var, (Object) akVar, (Object) bkVar, (byte) 2);
                        gt7Var.setOnValueChangedListener(egVar);
                        akVar.setMinValue(0);
                        akVar.setMaxValue(23);
                        linearLayout.addView(akVar, f2i.l(0.2f, 0, jq7.s4));
                        akVar.setFormatter(new wh((byte) 6));
                        akVar.setOnValueChangedListener(egVar);
                        bkVar.setMinValue(0);
                        bkVar.setMaxValue(59);
                        bkVar.setValue(0);
                        bkVar.setFormatter(new wh((byte) 7));
                        linearLayout.addView(bkVar, f2i.l(0.3f, 0, jq7.s4));
                        bkVar.setOnValueChangedListener(egVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            vz9Var = vz9Var2;
                            njVar = njVar2;
                            t25Var = t25Var3;
                        } else {
                            t25Var = t25Var3;
                            long j4 = currentTimeMillis * 1000;
                            vz9Var = vz9Var2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            njVar = njVar2;
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                bkVar.setValue(calendar.get(12));
                                akVar.setValue(calendar.get(11));
                                gt7Var.setValue(timeInMillis);
                            }
                        }
                        sk.g(null, null, 0L, 0L, 0, gt7Var, akVar, bkVar);
                        acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(pm.o());
                        int M = pm.M(8.0f);
                        acVar.setBackgroundDrawable(eve.h0(M, M, M, M, v04, v05, v05));
                        acVar.setText(md6.M0(2131745051, null));
                        njVar.addView(acVar, f2i.t(-1, 48, 83, 16, 15, 16, 16));
                        t25 t25Var4 = t25Var;
                        t25Var2 = t25Var4;
                        acVar.setOnClickListener(new sh(gt7Var, akVar, bkVar, calendar, qo9Var, t25Var4, (byte) 1));
                        ny0 ny0Var = (ny0) t25Var2.a;
                        ny0Var.Q = njVar;
                        ny0Var.show();
                        ny0Var.p0(v02);
                        ny0Var.E(v02);
                    }
                    ch chVar = new ch(vz9Var, zArr, (byte) 14);
                    ny0 ny0Var2 = (ny0) t25Var2.a;
                    ny0Var2.J0 = chVar;
                    ny0Var2.show();
                    vz9Var.x = ny0Var2;
                    vz9Var.a(false);
                    break;
                }
                break;
            case 9:
                s1a s1aVar = (s1a) this.b;
                j71 j71Var = (j71) this.c;
                HashSet hashSet2 = s1aVar.T1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = s1aVar.S1.l;
                        int size2 = arrayList4.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                Object obj7 = arrayList4.get(i2);
                                i2++;
                                btcVar = (btc) obj7;
                                int i3 = btcVar.msg_id;
                                if ((i3 == 0 || i3 != longValue) && btcVar.saved_id != longValue) {
                                }
                            } else {
                                btcVar = null;
                            }
                        }
                        if (btcVar != null) {
                            arrayList3.add(btcVar);
                        }
                    }
                    j71Var.a(arrayList3);
                    s1aVar.dismiss();
                    break;
                }
                break;
            case 10:
                r1a r1aVar = (r1a) this.b;
                q1a q1aVar = (q1a) this.c;
                eva evaVar = r1aVar.c.S1;
                evaVar.e = !evaVar.e;
                q1aVar.run();
                evaVar.k(true);
                break;
            case 11:
                v1a v1aVar = (v1a) this.b;
                ho7 ho7Var = (ho7) this.c;
                if (v1aVar.T1.g() != 0) {
                    ho7Var.a(new ArrayList(v1aVar.U1.values()));
                    v1aVar.dismiss();
                    break;
                }
                break;
            case 12:
                q3a q3aVar = (q3a) this.b;
                qe9 qe9Var = (qe9) this.c;
                e61 e61Var = q3aVar.o1;
                if (e61Var.h0 && !e61Var.U) {
                    pm.x1(q3aVar.l1);
                    e61Var.setLoading(true);
                    qe9Var.a(q3aVar.x1);
                    break;
                }
                break;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder2 = (AlertDialog$Builder) this.c;
                sessionsActivity.getClass();
                alertDialog$Builder2.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? jq7.M2 : num.intValue() == 3 ? 365 : 0;
                nyd nydVar = new nyd();
                nydVar.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                aaa aaaVar = sessionsActivity.a;
                if (aaaVar != null) {
                    aaaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(nydVar, new gf1(b));
                break;
            case 14:
                sja sjaVar = (sja) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        sjaVar.X(s7Var.getFilter());
                        break;
                    }
                }
                break;
            case 15:
                ena enaVar = (ena) this.b;
                dna dnaVar = (dna) this.c;
                String str3 = dnaVar.a;
                if (dnaVar.p0) {
                    if (DictationAsr.L()) {
                        DictationAsr.B0(str3);
                    } else {
                        DictationAsr.C0(str3, !DictationAsr.P(str3));
                    }
                } else if (!dnaVar.r0) {
                    if (dnaVar.q0) {
                        DictationAsr.e0(str3);
                        if (DictationAsr.L()) {
                            DictationAsr.B0(str3);
                        } else {
                            DictationAsr.C0(str3, true);
                        }
                    } else {
                        DictationAsr.E(dnaVar.L, str3);
                    }
                }
                dnaVar.f();
                enaVar.r0();
                break;
            case 16:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(oxa.S0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 17:
                mpa mpaVar = (mpa) this.b;
                ArrayList<ewc> arrayList5 = (ArrayList) this.c;
                hpa hpaVar = mpaVar.i2;
                int i5 = mpaVar.t2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        ipa ipaVar2 = new ipa(hpaVar.getUpgradeBackdropAttribute(), hpaVar.getUpgradePatternAttribute(), hpaVar.getUpgradeImageViewAttribute());
                        mpaVar.n2 = ipaVar2;
                        hpaVar.setPreviewAttributes(ipaVar2);
                        mpaVar.X0(2);
                        break;
                    }
                } else {
                    hpaVar.setPreviewingAttributes(arrayList5);
                    mpaVar.X0(1);
                    break;
                }
                break;
            case 18:
                zb zbVar = (zb) this.b;
                ipa ipaVar3 = (ipa) this.c;
                mpa mpaVar2 = (mpa) zbVar.U;
                int i6 = mpaVar2.t2;
                hpa hpaVar2 = mpaVar2.i2;
                if (i6 == 1) {
                    mpaVar2.n2 = new ipa(hpaVar2.getUpgradeBackdropAttribute(), hpaVar2.getUpgradePatternAttribute(), hpaVar2.getUpgradeImageViewAttribute());
                    mpaVar2.X0(2);
                }
                int i7 = mpaVar2.d2.s;
                ipa ipaVar4 = mpaVar2.n2;
                if (ipaVar4 != null) {
                    qwc qwcVar = ipaVar4.a;
                    swc swcVar = ipaVar4.c;
                    wwc wwcVar = ipaVar4.b;
                    if (i7 == 1) {
                        ipaVar = new ipa(ipaVar3.a, wwcVar, swcVar);
                    } else if (i7 == 2) {
                        ipaVar = new ipa(qwcVar, ipaVar3.b, swcVar);
                    } else if (i7 == 0) {
                        ipaVar = new ipa(qwcVar, wwcVar, ipaVar3.c);
                    }
                }
                mpaVar2.n2 = ipaVar;
                hpaVar2.setPreviewAttributes(ipaVar);
                mpaVar2.Z0();
                break;
            case 19:
                bta btaVar = (bta) this.b;
                gg2 gg2Var = (gg2) this.c;
                boolean z2 = !btaVar.B3;
                btaVar.B3 = z2;
                gg2Var.c(z2, true);
                break;
            case 20:
                i4h.w(((bta) this.b).getContext(), ((dsd) this.c).fragment_listed_url, false);
                break;
            case 21:
                ((bta) this.b).w2((CharSequence) this.c);
                break;
            case 22:
                i4h.u((Context) this.b, ((nyc) this.c).transaction_url);
                break;
            case 23:
                bza bzaVar = (bza) this.b;
                rza rzaVar = (rza) this.c;
                tza tzaVar = bzaVar.h0;
                tzaVar.getOrCreateStoryViewer().G(tzaVar.getParentActivity(), rzaVar.b(), tzaVar.G0, w3b.a(tzaVar.W));
                break;
            case 24:
                fza fzaVar = (fza) this.b;
                x56 x56Var = (x56) this.c;
                int i8 = fzaVar.c;
                gza gzaVar = fzaVar.d;
                el4 el4Var = fzaVar.a;
                if (el4Var.c) {
                    ArrayList arrayList6 = gzaVar.n;
                    gh0 gh0Var = gzaVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            z = true;
                        } else if (i9 == i8 || !((fza) arrayList6.get(i9)).a.c || !((fza) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    gzaVar.f();
                    if (!z) {
                        el4Var.setChecked(!el4Var.b);
                        x56Var.n = el4Var.b;
                        gzaVar.b.z();
                        if (gzaVar.r.c > 0 && i8 < gh0Var.d.size()) {
                            ((x56) gh0Var.d.get(i8)).n = el4Var.b;
                            gh0Var.z();
                            break;
                        }
                    } else {
                        pm.E3(el4Var);
                        break;
                    }
                }
                break;
            case 25:
                e1b e1bVar = (e1b) this.b;
                w42 w42Var = (w42) this.c;
                b1b[] b1bVarArr = e1bVar.L;
                if (b1bVarArr != null && b1bVarArr.length != 0 && e1bVar.M != null && (j = e1bVar.j(e1bVar.r0, e1bVar.s0)) != null) {
                    w42Var.a(j);
                    break;
                }
                break;
            case 26:
                e2b e2bVar = (e2b) this.b;
                p0b p0bVar = (p0b) this.c;
                aw2.e().l(e2bVar.r.f2);
                aw2.e().n(p0bVar);
                break;
            case 27:
                h6b h6bVar = (h6b) this.b;
                l3b l3bVar = (l3b) this.c;
                qu3 qu3Var = h6bVar.S1;
                try {
                    charSequence = ((ClipboardManager) h6bVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(h6bVar.getContext());
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
                if (charSequence != null) {
                    qu3Var.d.setText(charSequence.toString());
                    pu3 pu3Var = qu3Var.d;
                    pu3Var.setSelection(0, pu3Var.getText().length());
                }
                l3bVar.run();
                break;
            case 28:
                e9b e9bVar = (e9b) this.b;
                new q6b((Activity) this.c, e9bVar.c, true, e9bVar.B0, new o7b(e9bVar, (byte) 21), e9bVar.a).show();
                break;
            default:
                ((ik3) this.b).a((gqd) this.c);
                break;
        }
    }
}
