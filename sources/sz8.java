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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sz8(Context context, TL_stars.StarsTransaction starsTransaction) {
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
        wbd wbdVar;
        TL_stars.SavedStarGift savedStarGift;
        x5b j;
        byte b = 2;
        wbd wbdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        ota otaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                vz8 vz8Var = (vz8) this.c;
                Context context = (Context) this.b;
                StringBuilder sb = new StringBuilder();
                String obj = vz8Var.a[0].getText().toString();
                String obj2 = vz8Var.a[3].getText().toString();
                String obj3 = vz8Var.a[2].getText().toString();
                String obj4 = vz8Var.a[1].getText().toString();
                String obj5 = vz8Var.a[4].getText().toString();
                try {
                    if (vz8Var.w != 3) {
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
                        if (vz8Var.w == 2) {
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
                            vz8Var.Z(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        p76 a = pz8.a();
                        a.o(vz8Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        vz8Var.Z(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                r09 r09Var = (r09) this.c;
                Context context2 = (Context) this.b;
                Uri C0 = gl.C0(r09Var.l1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        gl.X(context2).startActivityForResult(Intent.createChooser(intent, r09Var.m0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, sc6.M0(2131745178, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 3:
                r79 r79Var = (r79) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ArrayList arrayList = r79Var.S1;
                if (!arrayList.isEmpty()) {
                    f25 f25Var = r79Var.V1;
                    if (!f25Var.R) {
                        f25Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(fg3.n(tL_myBoost.peer)));
                        }
                        on0.a(chat.id, arrayList2, new ku0((Object) r79Var, (Object) chat, (Object) arrayList2, (Object) hashSet, (byte) 17), new sj7(r79Var, (byte) 27));
                        break;
                    }
                }
                break;
            case 4:
                ((xf9) this.c).e0((af9) this.b);
                break;
            case 5:
                wf9 wf9Var = (wf9) this.c;
                vf9 vf9Var = (vf9) this.b;
                gv5 I = gv5.I(wf9Var.c, wf9Var.J0, wf9Var.V1);
                I.b(R.drawable.menu_sort_value, sc6.M0(2131745858, null), new sf9(vf9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, sc6.M0(2131745862, null), new sf9(vf9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, sc6.M0(2131745860, null), new sf9(vf9Var, (byte) 5), false);
                I.t = false;
                I.j0 = true;
                I.d0(0.0f, gl.M(-8.0f));
                I.c0();
                break;
            case 6:
                ((gj9) this.c).i0((Context) this.b, view);
                break;
            case 7:
                n2a n2aVar = (n2a) this.c;
                Context context4 = (Context) this.b;
                if (n2aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    kz9 kz9Var = new kz9(n2aVar, zArr, b);
                    Pattern pattern = ij.a;
                    if (context4 != null) {
                        int w0 = pqb.w0(null, pqb.j5, false);
                        int w02 = pqb.w0(null, pqb.h5, false);
                        pqb.w0(null, pqb.Aj, false);
                        pqb.w0(null, pqb.Ej, false);
                        pqb.w0(null, pqb.E8, false);
                        pqb.w0(null, pqb.G8, false);
                        pqb.w0(null, pqb.i6, false);
                        int w03 = pqb.w0(null, pqb.Ji, false);
                        int w04 = pqb.w0(null, pqb.Fi, false);
                        int w05 = pqb.w0(null, pqb.Hi, false);
                        wbd wbdVar3 = new wbd(context4, (kqb) null);
                        ((nx0) wbdVar3.b).w0 = false;
                        cs7 cs7Var = new cs7(context4, null);
                        cs7Var.setTextColor(w0);
                        cs7Var.setTextOffset(gl.M(10.0f));
                        cs7Var.setItemCount(5);
                        ni niVar = new ni(context4, null);
                        niVar.setItemCount(5);
                        niVar.setTextColor(w0);
                        niVar.setTextOffset(-gl.M(10.0f));
                        oi oiVar = new oi(context4, null);
                        oiVar.setItemCount(5);
                        oiVar.setTextColor(w0);
                        oiVar.setTextOffset(-gl.M(34.0f));
                        zh zhVar = new zh(context4, cs7Var, niVar, oiVar, (byte) 4);
                        zhVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        zhVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(sc6.M0(2131745246, null));
                        textView.setTextColor(w0);
                        ks2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new p8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        zhVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        wb wbVar = new wb(context4, (byte) 4);
                        linearLayout.addView(cs7Var, que.l(0.5f, 0, ep7.s4));
                        cs7Var.setMinValue(0);
                        cs7Var.setMaxValue(365);
                        cs7Var.setWrapSelectorWheel(false);
                        cs7Var.setFormatter(new ag((byte) 4));
                        he heVar = new he((Object) cs7Var, (Object) niVar, (Object) oiVar, (byte) 2);
                        cs7Var.setOnValueChangedListener(heVar);
                        niVar.setMinValue(0);
                        niVar.setMaxValue(23);
                        linearLayout.addView(niVar, que.l(0.2f, 0, ep7.s4));
                        niVar.setFormatter(new ag((byte) 5));
                        niVar.setOnValueChangedListener(heVar);
                        oiVar.setMinValue(0);
                        oiVar.setMaxValue(59);
                        oiVar.setValue(0);
                        oiVar.setFormatter(new ag((byte) 6));
                        linearLayout.addView(oiVar, que.l(0.3f, 0, ep7.s4));
                        oiVar.setOnValueChangedListener(heVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            wbdVar = wbdVar3;
                        } else {
                            long j2 = currentTimeMillis * 1000;
                            wbdVar = wbdVar3;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j2);
                            if (timeInMillis >= 0) {
                                oiVar.setValue(calendar.get(12));
                                niVar.setValue(calendar.get(11));
                                cs7Var.setValue(timeInMillis);
                            }
                        }
                        ij.g(null, null, 0L, 0L, 0, cs7Var, niVar, oiVar);
                        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                        wbVar.setGravity(17);
                        wbVar.setTextColor(w03);
                        wbVar.setTextSize(1, 14.0f);
                        wbVar.setTypeface(gl.o());
                        int M = gl.M(8.0f);
                        wbVar.setBackgroundDrawable(pqb.i0(M, M, M, M, w04, w05, w05));
                        wbVar.setText(sc6.M0(2131745248, null));
                        zhVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
                        wbd wbdVar4 = wbdVar;
                        wbdVar2 = wbdVar4;
                        wbVar.setOnClickListener(new wf(cs7Var, niVar, oiVar, calendar, kz9Var, wbdVar4, (byte) 1));
                        nx0 nx0Var = (nx0) wbdVar2.b;
                        nx0Var.O = zhVar;
                        nx0Var.show();
                        nx0Var.s0(w02);
                        nx0Var.K(w02);
                    }
                    ff ffVar = new ff(n2aVar, zArr, (byte) 14);
                    nx0 nx0Var2 = (nx0) wbdVar2.b;
                    nx0Var2.I0 = ffVar;
                    nx0Var2.show();
                    n2aVar.x = nx0Var2;
                    n2aVar.a(false);
                    break;
                }
                break;
            case 8:
                s4a s4aVar = (s4a) this.c;
                j61 j61Var = (j61) this.b;
                HashSet hashSet2 = s4aVar.U1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = s4aVar.T1.l;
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
                    s4aVar.dismiss();
                    break;
                }
                break;
            case 9:
                r4a r4aVar = (r4a) this.c;
                q4a q4aVar = (q4a) this.b;
                nza nzaVar = r4aVar.c.T1;
                nzaVar.e = !nzaVar.e;
                q4aVar.run();
                nzaVar.k(true);
                break;
            case 10:
                v4a v4aVar = (v4a) this.c;
                iv7 iv7Var = (iv7) this.b;
                if (v4aVar.U1.g() != 0) {
                    iv7Var.a(new ArrayList(v4aVar.V1.values()));
                    v4aVar.dismiss();
                    break;
                }
                break;
            case 11:
                s6a s6aVar = (s6a) this.c;
                tw9 tw9Var = (tw9) this.b;
                d51 d51Var = s6aVar.p1;
                if (d51Var.e0 && !d51Var.R) {
                    gl.u1(s6aVar.m1);
                    d51Var.setLoading(true);
                    tw9Var.a(s6aVar.y1);
                    break;
                }
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.b;
                sessionsActivity.getClass();
                alertDialog$Builder.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? ep7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                kda kdaVar = sessionsActivity.a;
                if (kdaVar != null) {
                    kdaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new gf2(r13));
                break;
            case 13:
                ira iraVar = (ira) this.c;
                hra hraVar = (hra) this.b;
                if (hraVar.a0) {
                    boolean y = DictationAsr.y();
                    String str3 = hraVar.a;
                    if (y) {
                        DictationAsr.b0(str3);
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
                        SharedPreferences.Editor putString = ce7.e1().edit().putString("asr_langs", sb2.toString());
                        if (sb2.length() == 0) {
                            putString.putBoolean("asr_auto", true);
                        }
                        putString.apply();
                    }
                } else if (!hraVar.b0) {
                    DictationAsr.t(hraVar.h);
                }
                hraVar.e();
                iraVar.e0();
                break;
            case 14:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                editTextBoldCursor.setText(b2b.J0(((Long) this.b).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 15:
                sta staVar = (sta) this.c;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.b;
                mta mtaVar = staVar.j2;
                int i5 = staVar.u2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        ota otaVar2 = new ota(mtaVar.getUpgradeBackdropAttribute(), mtaVar.getUpgradePatternAttribute(), mtaVar.getUpgradeImageViewAttribute());
                        staVar.o2 = otaVar2;
                        mtaVar.setPreviewAttributes(otaVar2);
                        staVar.c1(2);
                        break;
                    }
                } else {
                    mtaVar.setPreviewingAttributes(arrayList5);
                    staVar.c1(1);
                    break;
                }
                break;
            case 16:
                nta ntaVar = (nta) this.c;
                ota otaVar3 = (ota) this.b;
                sta staVar2 = ntaVar.Q;
                int i6 = staVar2.u2;
                mta mtaVar2 = staVar2.j2;
                if (i6 == 1) {
                    staVar2.o2 = new ota(mtaVar2.getUpgradeBackdropAttribute(), mtaVar2.getUpgradePatternAttribute(), mtaVar2.getUpgradeImageViewAttribute());
                    staVar2.c1(2);
                }
                int i7 = staVar2.e2.s;
                ota otaVar4 = staVar2.o2;
                if (otaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = otaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = otaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = otaVar4.b;
                    if (i7 == 1) {
                        otaVar = new ota(otaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        otaVar = new ota(stargiftattributebackdrop, otaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        otaVar = new ota(stargiftattributebackdrop, stargiftattributepattern, otaVar3.c);
                    }
                }
                staVar2.o2 = otaVar;
                mtaVar2.setPreviewAttributes(otaVar);
                staVar2.e1();
                break;
            case 17:
                kxa kxaVar = (kxa) this.c;
                bh2 bh2Var = (bh2) this.b;
                boolean z2 = !kxaVar.v3;
                kxaVar.v3 = z2;
                bh2Var.c(z2, true);
                break;
            case 18:
                n01.w(((kxa) this.c).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.b).fragment_listed_url, false);
                break;
            case 19:
                ((kxa) this.c).u2((CharSequence) this.b);
                break;
            case 20:
                jwa jwaVar = (jwa) this.c;
                kqb kqbVar = (kqb) this.b;
                if (jwaVar.F.getAlpha() >= 1.0f && !jwaVar.i0 && !jwaVar.k0 && jwaVar.e0 != null) {
                    new sta(jwaVar.getContext(), kqbVar, jwaVar.a0, jwaVar.d0, jwaVar.e0, true).show();
                    break;
                }
                break;
            case 21:
                n01.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 22:
                p3b p3bVar = (p3b) this.c;
                h4b h4bVar = (h4b) this.b;
                k4b k4bVar = p3bVar.e0;
                k4bVar.getOrCreateStoryViewer().G(k4bVar.getParentActivity(), h4bVar.b(), k4bVar.D0, a9b.a(k4bVar.T));
                break;
            case 23:
                t3b t3bVar = (t3b) this.c;
                r56 r56Var = (r56) this.b;
                int i8 = t3bVar.c;
                u3b u3bVar = t3bVar.d;
                ol4 ol4Var = t3bVar.a;
                if (ol4Var.c) {
                    ArrayList arrayList6 = u3bVar.n;
                    pf0 pf0Var = u3bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            z = true;
                        } else if (i9 == i8 || !((t3b) arrayList6.get(i9)).a.c || !((t3b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    u3bVar.f();
                    if (!z) {
                        ol4Var.setChecked(!ol4Var.b);
                        r56Var.n = ol4Var.b;
                        u3bVar.b.z();
                        if (u3bVar.r.c > 0 && i8 < pf0Var.d.size()) {
                            ((r56) pf0Var.d.get(i8)).n = ol4Var.b;
                            pf0Var.z();
                            break;
                        }
                    } else {
                        gl.A3(ol4Var);
                        break;
                    }
                }
                break;
            case 24:
                a6b a6bVar = (a6b) this.c;
                k52 k52Var = (k52) this.b;
                x5b[] x5bVarArr = a6bVar.I;
                if (x5bVarArr != null && x5bVarArr.length != 0 && a6bVar.J != null && (j = a6bVar.j(a6bVar.o0, a6bVar.p0)) != null) {
                    k52Var.a(j);
                    break;
                }
                break;
            case 25:
                e7b e7bVar = (e7b) this.c;
                m5b m5bVar = (m5b) this.b;
                ax2.e().l(e7bVar.r.g2);
                ax2.e().n(m5bVar);
                break;
            case 26:
                hbb hbbVar = (hbb) this.c;
                h0b h0bVar = (h0b) this.b;
                ju3 ju3Var = hbbVar.T1;
                try {
                    charSequence = ((ClipboardManager) hbbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(hbbVar.getContext());
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
                if (charSequence != null) {
                    ju3Var.d.setText(charSequence.toString());
                    iu3 iu3Var = ju3Var.d;
                    iu3Var.setSelection(0, iu3Var.getText().length());
                }
                h0bVar.run();
                break;
            case 27:
                jeb jebVar = (jeb) this.c;
                new vbb((Activity) this.b, jebVar.c, true, jebVar.y0, new vcb(jebVar, (byte) 19), jebVar.a).show();
                break;
            case 28:
                ((ik3) this.c).a((TLRPC.TL_payments_checkedGiftCode) this.b);
                break;
            default:
                ((ik3) this.c).a((TLRPC.Chat) this.b);
                break;
        }
    }

    public /* synthetic */ sz8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
