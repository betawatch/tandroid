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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e29 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e29(Context context, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 22;
        this.b = context;
        this.c = starsTransaction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02bb  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String str;
        red redVar;
        TL_stars.SavedStarGift savedStarGift;
        i8b j;
        byte b = 2;
        red redVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        awa awaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                h29 h29Var = (h29) this.c;
                Context context = (Context) this.b;
                StringBuilder sb = new StringBuilder();
                String obj = h29Var.a[0].getText().toString();
                String obj2 = h29Var.a[3].getText().toString();
                String obj3 = h29Var.a[2].getText().toString();
                String obj4 = h29Var.a[1].getText().toString();
                String obj5 = h29Var.a[4].getText().toString();
                try {
                    if (h29Var.w != 3) {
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
                        if (h29Var.w == 2) {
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
                            h29Var.a0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        q96 a = b29.a();
                        a.o(h29Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        h29Var.a0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                c39 c39Var = (c39) this.c;
                Context context2 = (Context) this.b;
                Uri C0 = gl.C0(c39Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        gl.X(context2).startActivityForResult(Intent.createChooser(intent, c39Var.k0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, ve6.M0(2131745178, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 3:
                z99 z99Var = (z99) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ArrayList arrayList = z99Var.O1;
                if (!arrayList.isEmpty()) {
                    y35 y35Var = z99Var.R1;
                    if (!y35Var.R) {
                        y35Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(bh3.n(tL_myBoost.peer)));
                        }
                        zn0.a(chat.id, arrayList2, new wu0((Object) z99Var, (Object) chat, (Object) arrayList2, (Object) hashSet, (byte) 17), new vl7(z99Var, (byte) 27));
                        break;
                    }
                }
                break;
            case 4:
                ((ii9) this.c).f0((lh9) this.b);
                break;
            case 5:
                hi9 hi9Var = (hi9) this.c;
                gi9 gi9Var = (gi9) this.b;
                ix5 I = ix5.I(hi9Var.c, hi9Var.H0, hi9Var.R1);
                I.b(R.drawable.menu_sort_value, ve6.M0(2131745858, null), new di9(gi9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, ve6.M0(2131745862, null), new di9(gi9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, ve6.M0(2131745860, null), new di9(gi9Var, (byte) 5), false);
                I.t = false;
                I.j0 = true;
                I.d0(0.0f, gl.M(-8.0f));
                I.c0();
                break;
            case 6:
                ((ql9) this.c).j0((Context) this.b, view);
                break;
            case 7:
                w4a w4aVar = (w4a) this.c;
                Context context4 = (Context) this.b;
                if (w4aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    t1a t1aVar = new t1a(w4aVar, zArr, b);
                    Pattern pattern = ij.a;
                    if (context4 != null) {
                        int w0 = ctb.w0(null, ctb.j5, false);
                        int w02 = ctb.w0(null, ctb.h5, false);
                        ctb.w0(null, ctb.Aj, false);
                        ctb.w0(null, ctb.Ej, false);
                        ctb.w0(null, ctb.E8, false);
                        ctb.w0(null, ctb.G8, false);
                        ctb.w0(null, ctb.i6, false);
                        int w03 = ctb.w0(null, ctb.Ji, false);
                        int w04 = ctb.w0(null, ctb.Fi, false);
                        int w05 = ctb.w0(null, ctb.Hi, false);
                        red redVar3 = new red(context4, null);
                        ((yx0) redVar3.a).u0 = false;
                        ou7 ou7Var = new ou7(context4, null);
                        ou7Var.setTextColor(w0);
                        ou7Var.setTextOffset(gl.M(10.0f));
                        ou7Var.setItemCount(5);
                        ni niVar = new ni(context4, null);
                        niVar.setItemCount(5);
                        niVar.setTextColor(w0);
                        niVar.setTextOffset(-gl.M(10.0f));
                        oi oiVar = new oi(context4, null);
                        oiVar.setItemCount(5);
                        oiVar.setTextColor(w0);
                        oiVar.setTextOffset(-gl.M(34.0f));
                        zh zhVar = new zh(context4, ou7Var, niVar, oiVar, (byte) 4);
                        zhVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        zhVar.addView(frameLayout, uxe.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(ve6.M0(2131745246, null));
                        textView.setTextColor(w0);
                        et2.s(textView, 1, 20.0f);
                        frameLayout.addView(textView, uxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new p8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        zhVar.addView(linearLayout, uxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        wb wbVar = new wb(context4, (byte) 4);
                        linearLayout.addView(ou7Var, uxe.l(0.5f, 0, nr7.s4));
                        ou7Var.setMinValue(0);
                        ou7Var.setMaxValue(365);
                        ou7Var.setWrapSelectorWheel(false);
                        ou7Var.setFormatter(new ag((byte) 4));
                        he heVar = new he((Object) ou7Var, (Object) niVar, (Object) oiVar, (byte) 2);
                        ou7Var.setOnValueChangedListener(heVar);
                        niVar.setMinValue(0);
                        niVar.setMaxValue(23);
                        linearLayout.addView(niVar, uxe.l(0.2f, 0, nr7.s4));
                        niVar.setFormatter(new ag((byte) 5));
                        niVar.setOnValueChangedListener(heVar);
                        oiVar.setMinValue(0);
                        oiVar.setMaxValue(59);
                        oiVar.setValue(0);
                        oiVar.setFormatter(new ag((byte) 6));
                        linearLayout.addView(oiVar, uxe.l(0.3f, 0, nr7.s4));
                        oiVar.setOnValueChangedListener(heVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            redVar = redVar3;
                        } else {
                            long j2 = currentTimeMillis * 1000;
                            redVar = redVar3;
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
                                ou7Var.setValue(timeInMillis);
                            }
                        }
                        ij.g(null, null, 0L, 0L, 0, ou7Var, niVar, oiVar);
                        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                        wbVar.setGravity(17);
                        wbVar.setTextColor(w03);
                        wbVar.setTextSize(1, 14.0f);
                        wbVar.setTypeface(gl.o());
                        int M = gl.M(8.0f);
                        wbVar.setBackgroundDrawable(ctb.i0(M, M, M, M, w04, w05, w05));
                        wbVar.setText(ve6.M0(2131745248, null));
                        zhVar.addView(wbVar, uxe.t(-1, 48, 83, 16, 15, 16, 16));
                        red redVar4 = redVar;
                        redVar2 = redVar4;
                        wbVar.setOnClickListener(new wf(ou7Var, niVar, oiVar, calendar, t1aVar, redVar4, (byte) 1));
                        yx0 yx0Var = (yx0) redVar2.a;
                        yx0Var.N = zhVar;
                        yx0Var.show();
                        yx0Var.o0(w02);
                        yx0Var.H(w02);
                    }
                    ff ffVar = new ff(w4aVar, zArr, (byte) 14);
                    yx0 yx0Var2 = (yx0) redVar2.a;
                    yx0Var2.G0 = ffVar;
                    yx0Var2.show();
                    w4aVar.x = yx0Var2;
                    w4aVar.a(false);
                    break;
                }
                break;
            case 8:
                c7a c7aVar = (c7a) this.c;
                u61 u61Var = (u61) this.b;
                HashSet hashSet2 = c7aVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = c7aVar.P1.l;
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
                    u61Var.a(arrayList3);
                    c7aVar.dismiss();
                    break;
                }
                break;
            case 9:
                b7a b7aVar = (b7a) this.c;
                a7a a7aVar = (a7a) this.b;
                z1b z1bVar = b7aVar.c.P1;
                z1bVar.e = !z1bVar.e;
                a7aVar.run();
                z1bVar.k(true);
                break;
            case 10:
                f7a f7aVar = (f7a) this.c;
                tx7 tx7Var = (tx7) this.b;
                if (f7aVar.Q1.g() != 0) {
                    tx7Var.a(new ArrayList(f7aVar.R1.values()));
                    f7aVar.dismiss();
                    break;
                }
                break;
            case 11:
                c9a c9aVar = (c9a) this.c;
                yv9 yv9Var = (yv9) this.b;
                o51 o51Var = c9aVar.l1;
                if (o51Var.e0 && !o51Var.R) {
                    gl.u1(c9aVar.i1);
                    o51Var.setLoading(true);
                    yv9Var.a(c9aVar.u1);
                    break;
                }
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.b;
                sessionsActivity.getClass();
                alertDialog$Builder.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? nr7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                ufa ufaVar = sessionsActivity.a;
                if (ufaVar != null) {
                    ufaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new ag2(r13));
                break;
            case 13:
                kqa kqaVar = (kqa) this.c;
                q7 q7Var = (q7) this.b;
                if (q7Var.getFilter().h) {
                    if (!q7Var.a.f) {
                        q7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        kqaVar.X(q7Var.getFilter());
                        break;
                    }
                }
                break;
            case 14:
                uta utaVar = (uta) this.c;
                tta ttaVar = (tta) this.b;
                if (ttaVar.a0) {
                    boolean y = DictationAsr.y();
                    String str3 = ttaVar.a;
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
                        SharedPreferences.Editor putString = fg7.e1().edit().putString("asr_langs", sb2.toString());
                        if (sb2.length() == 0) {
                            putString.putBoolean("asr_auto", true);
                        }
                        putString.apply();
                    }
                } else if (!ttaVar.b0) {
                    DictationAsr.t(ttaVar.h);
                }
                ttaVar.e();
                utaVar.f0();
                break;
            case 15:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                editTextBoldCursor.setText(l4b.J0(((Long) this.b).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 16:
                ewa ewaVar = (ewa) this.c;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.b;
                yva yvaVar = ewaVar.f2;
                int i5 = ewaVar.q2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        awa awaVar2 = new awa(yvaVar.getUpgradeBackdropAttribute(), yvaVar.getUpgradePatternAttribute(), yvaVar.getUpgradeImageViewAttribute());
                        ewaVar.k2 = awaVar2;
                        yvaVar.setPreviewAttributes(awaVar2);
                        ewaVar.W0(2);
                        break;
                    }
                } else {
                    yvaVar.setPreviewingAttributes(arrayList5);
                    ewaVar.W0(1);
                    break;
                }
                break;
            case 17:
                zva zvaVar = (zva) this.c;
                awa awaVar3 = (awa) this.b;
                ewa ewaVar2 = zvaVar.Q;
                int i6 = ewaVar2.q2;
                yva yvaVar2 = ewaVar2.f2;
                if (i6 == 1) {
                    ewaVar2.k2 = new awa(yvaVar2.getUpgradeBackdropAttribute(), yvaVar2.getUpgradePatternAttribute(), yvaVar2.getUpgradeImageViewAttribute());
                    ewaVar2.W0(2);
                }
                int i7 = ewaVar2.a2.s;
                awa awaVar4 = ewaVar2.k2;
                if (awaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = awaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = awaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = awaVar4.b;
                    if (i7 == 1) {
                        awaVar = new awa(awaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        awaVar = new awa(stargiftattributebackdrop, awaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        awaVar = new awa(stargiftattributebackdrop, stargiftattributepattern, awaVar3.c);
                    }
                }
                ewaVar2.k2 = awaVar;
                yvaVar2.setPreviewAttributes(awaVar);
                ewaVar2.Y0();
                break;
            case 18:
                wza wzaVar = (wza) this.c;
                vh2 vh2Var = (vh2) this.b;
                boolean z2 = !wzaVar.r3;
                wzaVar.r3 = z2;
                vh2Var.c(z2, true);
                break;
            case 19:
                y01.w(((wza) this.c).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.b).fragment_listed_url, false);
                break;
            case 20:
                ((wza) this.c).o2((CharSequence) this.b);
                break;
            case 21:
                vya vyaVar = (vya) this.c;
                ysb ysbVar = (ysb) this.b;
                if (vyaVar.F.getAlpha() >= 1.0f && !vyaVar.i0 && !vyaVar.k0 && vyaVar.e0 != null) {
                    new ewa(vyaVar.getContext(), ysbVar, vyaVar.a0, vyaVar.d0, vyaVar.e0, true).show();
                    break;
                }
                break;
            case 22:
                y01.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 23:
                a6b a6bVar = (a6b) this.c;
                s6b s6bVar = (s6b) this.b;
                v6b v6bVar = a6bVar.e0;
                v6bVar.getOrCreateStoryViewer().G(v6bVar.getParentActivity(), s6bVar.b(), v6bVar.D0, lbb.a(v6bVar.T));
                break;
            case 24:
                e6b e6bVar = (e6b) this.c;
                s76 s76Var = (s76) this.b;
                int i8 = e6bVar.c;
                f6b f6bVar = e6bVar.d;
                rm4 rm4Var = e6bVar.a;
                if (rm4Var.c) {
                    ArrayList arrayList6 = f6bVar.n;
                    zf0 zf0Var = f6bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            z = true;
                        } else if (i9 == i8 || !((e6b) arrayList6.get(i9)).a.c || !((e6b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    f6bVar.f();
                    if (!z) {
                        rm4Var.setChecked(!rm4Var.b);
                        s76Var.n = rm4Var.b;
                        f6bVar.b.z();
                        if (f6bVar.r.c > 0 && i8 < zf0Var.d.size()) {
                            ((s76) zf0Var.d.get(i8)).n = rm4Var.b;
                            zf0Var.z();
                            break;
                        }
                    } else {
                        gl.A3(rm4Var);
                        break;
                    }
                }
                break;
            case 25:
                l8b l8bVar = (l8b) this.c;
                b62 b62Var = (b62) this.b;
                i8b[] i8bVarArr = l8bVar.I;
                if (i8bVarArr != null && i8bVarArr.length != 0 && l8bVar.J != null && (j = l8bVar.j(l8bVar.o0, l8bVar.p0)) != null) {
                    b62Var.a(j);
                    break;
                }
                break;
            case 26:
                p9b p9bVar = (p9b) this.c;
                x7b x7bVar = (x7b) this.b;
                vx2.e().l(p9bVar.r.c2);
                vx2.e().n(x7bVar);
                break;
            case 27:
                rdb rdbVar = (rdb) this.c;
                y1b y1bVar = (y1b) this.b;
                iv3 iv3Var = rdbVar.P1;
                try {
                    charSequence = ((ClipboardManager) rdbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(rdbVar.getContext());
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
                if (charSequence != null) {
                    iv3Var.d.setText(charSequence.toString());
                    hv3 hv3Var = iv3Var.d;
                    hv3Var.setSelection(0, hv3Var.getText().length());
                }
                y1bVar.run();
                break;
            case 28:
                ugb ugbVar = (ugb) this.c;
                new eeb((Activity) this.b, ugbVar.c, true, ugbVar.y0, new efb(ugbVar, (byte) 21), ugbVar.a).show();
                break;
            default:
                ((dl3) this.c).a((TLRPC.TL_payments_checkedGiftCode) this.b);
                break;
        }
    }

    public /* synthetic */ e29(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
