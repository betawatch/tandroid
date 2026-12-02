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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f29 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f29(Context context, TL_stars.StarsTransaction starsTransaction) {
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
        sed sedVar;
        TL_stars.SavedStarGift savedStarGift;
        j8b j;
        byte b = 2;
        sed sedVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        bwa bwaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                i29 i29Var = (i29) this.c;
                Context context = (Context) this.b;
                StringBuilder sb = new StringBuilder();
                String obj = i29Var.a[0].getText().toString();
                String obj2 = i29Var.a[3].getText().toString();
                String obj3 = i29Var.a[2].getText().toString();
                String obj4 = i29Var.a[1].getText().toString();
                String obj5 = i29Var.a[4].getText().toString();
                try {
                    if (i29Var.w != 3) {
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
                        if (i29Var.w == 2) {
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
                            i29Var.b0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        q96 a = c29.a();
                        a.o(i29Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        i29Var.b0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                d39 d39Var = (d39) this.c;
                Context context2 = (Context) this.b;
                Uri C0 = gl.C0(d39Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        gl.X(context2).startActivityForResult(Intent.createChooser(intent, d39Var.k0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, ue6.M0(2131745173, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 3:
                ba9 ba9Var = (ba9) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ArrayList arrayList = ba9Var.O1;
                if (!arrayList.isEmpty()) {
                    x35 x35Var = ba9Var.R1;
                    if (!x35Var.R) {
                        x35Var.setLoading(true);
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
                        zn0.a(chat.id, arrayList2, new wu0((Object) ba9Var, (Object) chat, (Object) arrayList2, (Object) hashSet, (byte) 17), new vl7(ba9Var, (byte) 27));
                        break;
                    }
                }
                break;
            case 4:
                ((ii9) this.c).g0((lh9) this.b);
                break;
            case 5:
                hi9 hi9Var = (hi9) this.c;
                gi9 gi9Var = (gi9) this.b;
                hx5 I = hx5.I(hi9Var.c, hi9Var.H0, hi9Var.R1);
                I.b(R.drawable.menu_sort_value, ue6.M0(2131745853, null), new di9(gi9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, ue6.M0(2131745857, null), new di9(gi9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, ue6.M0(2131745855, null), new di9(gi9Var, (byte) 5), false);
                I.t = false;
                I.j0 = true;
                I.d0(0.0f, gl.M(-8.0f));
                I.c0();
                break;
            case 6:
                ((rl9) this.c).k0((Context) this.b, view);
                break;
            case 7:
                x4a x4aVar = (x4a) this.c;
                Context context4 = (Context) this.b;
                if (x4aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    u1a u1aVar = new u1a(x4aVar, zArr, b);
                    Pattern pattern = ij.a;
                    if (context4 != null) {
                        int w0 = etb.w0(null, etb.j5, false);
                        int w02 = etb.w0(null, etb.h5, false);
                        etb.w0(null, etb.Aj, false);
                        etb.w0(null, etb.Ej, false);
                        etb.w0(null, etb.E8, false);
                        etb.w0(null, etb.G8, false);
                        etb.w0(null, etb.i6, false);
                        int w03 = etb.w0(null, etb.Ji, false);
                        int w04 = etb.w0(null, etb.Fi, false);
                        int w05 = etb.w0(null, etb.Hi, false);
                        sed sedVar3 = new sed(context4, null);
                        ((yx0) sedVar3.a).u0 = false;
                        pu7 pu7Var = new pu7(context4, null);
                        pu7Var.setTextColor(w0);
                        pu7Var.setTextOffset(gl.M(10.0f));
                        pu7Var.setItemCount(5);
                        ni niVar = new ni(context4, null);
                        niVar.setItemCount(5);
                        niVar.setTextColor(w0);
                        niVar.setTextOffset(-gl.M(10.0f));
                        oi oiVar = new oi(context4, null);
                        oiVar.setItemCount(5);
                        oiVar.setTextColor(w0);
                        oiVar.setTextOffset(-gl.M(34.0f));
                        zh zhVar = new zh(context4, pu7Var, niVar, oiVar, (byte) 4);
                        zhVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        zhVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(ue6.M0(2131745241, null));
                        textView.setTextColor(w0);
                        et2.s(textView, 1, 20.0f);
                        frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new p8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        zhVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        wb wbVar = new wb(context4, (byte) 4);
                        linearLayout.addView(pu7Var, vxe.l(0.5f, 0, or7.s4));
                        pu7Var.setMinValue(0);
                        pu7Var.setMaxValue(365);
                        pu7Var.setWrapSelectorWheel(false);
                        pu7Var.setFormatter(new ag((byte) 4));
                        he heVar = new he((Object) pu7Var, (Object) niVar, (Object) oiVar, (byte) 2);
                        pu7Var.setOnValueChangedListener(heVar);
                        niVar.setMinValue(0);
                        niVar.setMaxValue(23);
                        linearLayout.addView(niVar, vxe.l(0.2f, 0, or7.s4));
                        niVar.setFormatter(new ag((byte) 5));
                        niVar.setOnValueChangedListener(heVar);
                        oiVar.setMinValue(0);
                        oiVar.setMaxValue(59);
                        oiVar.setValue(0);
                        oiVar.setFormatter(new ag((byte) 6));
                        linearLayout.addView(oiVar, vxe.l(0.3f, 0, or7.s4));
                        oiVar.setOnValueChangedListener(heVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            sedVar = sedVar3;
                        } else {
                            long j2 = currentTimeMillis * 1000;
                            sedVar = sedVar3;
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
                                pu7Var.setValue(timeInMillis);
                            }
                        }
                        ij.g(null, null, 0L, 0L, 0, pu7Var, niVar, oiVar);
                        wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                        wbVar.setGravity(17);
                        wbVar.setTextColor(w03);
                        wbVar.setTextSize(1, 14.0f);
                        wbVar.setTypeface(gl.o());
                        int M = gl.M(8.0f);
                        wbVar.setBackgroundDrawable(etb.i0(M, M, M, M, w04, w05, w05));
                        wbVar.setText(ue6.M0(2131745243, null));
                        zhVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
                        sed sedVar4 = sedVar;
                        sedVar2 = sedVar4;
                        wbVar.setOnClickListener(new wf(pu7Var, niVar, oiVar, calendar, u1aVar, sedVar4, (byte) 1));
                        yx0 yx0Var = (yx0) sedVar2.a;
                        yx0Var.N = zhVar;
                        yx0Var.show();
                        yx0Var.o0(w02);
                        yx0Var.H(w02);
                    }
                    ff ffVar = new ff(x4aVar, zArr, (byte) 14);
                    yx0 yx0Var2 = (yx0) sedVar2.a;
                    yx0Var2.G0 = ffVar;
                    yx0Var2.show();
                    x4aVar.x = yx0Var2;
                    x4aVar.a(false);
                    break;
                }
                break;
            case 8:
                d7a d7aVar = (d7a) this.c;
                u61 u61Var = (u61) this.b;
                HashSet hashSet2 = d7aVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = d7aVar.P1.l;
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
                    d7aVar.dismiss();
                    break;
                }
                break;
            case 9:
                c7a c7aVar = (c7a) this.c;
                b7a b7aVar = (b7a) this.b;
                a2b a2bVar = c7aVar.c.P1;
                a2bVar.e = !a2bVar.e;
                b7aVar.run();
                a2bVar.k(true);
                break;
            case 10:
                g7a g7aVar = (g7a) this.c;
                ux7 ux7Var = (ux7) this.b;
                if (g7aVar.Q1.g() != 0) {
                    ux7Var.a(new ArrayList(g7aVar.R1.values()));
                    g7aVar.dismiss();
                    break;
                }
                break;
            case 11:
                d9a d9aVar = (d9a) this.c;
                zv9 zv9Var = (zv9) this.b;
                o51 o51Var = d9aVar.l1;
                if (o51Var.e0 && !o51Var.R) {
                    gl.u1(d9aVar.i1);
                    o51Var.setLoading(true);
                    zv9Var.a(d9aVar.u1);
                    break;
                }
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.b;
                sessionsActivity.getClass();
                alertDialog$Builder.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? or7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                vfa vfaVar = sessionsActivity.a;
                if (vfaVar != null) {
                    vfaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new ag2(r13));
                break;
            case 13:
                lqa lqaVar = (lqa) this.c;
                q7 q7Var = (q7) this.b;
                if (q7Var.getFilter().h) {
                    if (!q7Var.a.f) {
                        q7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        lqaVar.X(q7Var.getFilter());
                        break;
                    }
                }
                break;
            case 14:
                vta vtaVar = (vta) this.c;
                uta utaVar = (uta) this.b;
                if (utaVar.a0) {
                    boolean y = DictationAsr.y();
                    String str3 = utaVar.a;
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
                } else if (!utaVar.b0) {
                    DictationAsr.t(utaVar.h);
                }
                utaVar.e();
                vtaVar.g0();
                break;
            case 15:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                editTextBoldCursor.setText(m4b.K0(((Long) this.b).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 16:
                fwa fwaVar = (fwa) this.c;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.b;
                zva zvaVar = fwaVar.f2;
                int i5 = fwaVar.q2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        bwa bwaVar2 = new bwa(zvaVar.getUpgradeBackdropAttribute(), zvaVar.getUpgradePatternAttribute(), zvaVar.getUpgradeImageViewAttribute());
                        fwaVar.k2 = bwaVar2;
                        zvaVar.setPreviewAttributes(bwaVar2);
                        fwaVar.W0(2);
                        break;
                    }
                } else {
                    zvaVar.setPreviewingAttributes(arrayList5);
                    fwaVar.W0(1);
                    break;
                }
                break;
            case 17:
                awa awaVar = (awa) this.c;
                bwa bwaVar3 = (bwa) this.b;
                fwa fwaVar2 = awaVar.Q;
                int i6 = fwaVar2.q2;
                zva zvaVar2 = fwaVar2.f2;
                if (i6 == 1) {
                    fwaVar2.k2 = new bwa(zvaVar2.getUpgradeBackdropAttribute(), zvaVar2.getUpgradePatternAttribute(), zvaVar2.getUpgradeImageViewAttribute());
                    fwaVar2.W0(2);
                }
                int i7 = fwaVar2.a2.s;
                bwa bwaVar4 = fwaVar2.k2;
                if (bwaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = bwaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = bwaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = bwaVar4.b;
                    if (i7 == 1) {
                        bwaVar = new bwa(bwaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        bwaVar = new bwa(stargiftattributebackdrop, bwaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        bwaVar = new bwa(stargiftattributebackdrop, stargiftattributepattern, bwaVar3.c);
                    }
                }
                fwaVar2.k2 = bwaVar;
                zvaVar2.setPreviewAttributes(bwaVar);
                fwaVar2.Y0();
                break;
            case 18:
                xza xzaVar = (xza) this.c;
                vh2 vh2Var = (vh2) this.b;
                boolean z2 = !xzaVar.r3;
                xzaVar.r3 = z2;
                vh2Var.c(z2, true);
                break;
            case 19:
                y01.w(((xza) this.c).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.b).fragment_listed_url, false);
                break;
            case 20:
                ((xza) this.c).o2((CharSequence) this.b);
                break;
            case 21:
                wya wyaVar = (wya) this.c;
                atb atbVar = (atb) this.b;
                if (wyaVar.F.getAlpha() >= 1.0f && !wyaVar.i0 && !wyaVar.k0 && wyaVar.e0 != null) {
                    new fwa(wyaVar.getContext(), atbVar, wyaVar.a0, wyaVar.d0, wyaVar.e0, true).show();
                    break;
                }
                break;
            case 22:
                y01.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 23:
                b6b b6bVar = (b6b) this.c;
                t6b t6bVar = (t6b) this.b;
                w6b w6bVar = b6bVar.e0;
                w6bVar.getOrCreateStoryViewer().G(w6bVar.getParentActivity(), t6bVar.b(), w6bVar.D0, mbb.a(w6bVar.T));
                break;
            case 24:
                f6b f6bVar = (f6b) this.c;
                r76 r76Var = (r76) this.b;
                int i8 = f6bVar.c;
                g6b g6bVar = f6bVar.d;
                qm4 qm4Var = f6bVar.a;
                if (qm4Var.c) {
                    ArrayList arrayList6 = g6bVar.n;
                    zf0 zf0Var = g6bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            z = true;
                        } else if (i9 == i8 || !((f6b) arrayList6.get(i9)).a.c || !((f6b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    g6bVar.f();
                    if (!z) {
                        qm4Var.setChecked(!qm4Var.b);
                        r76Var.n = qm4Var.b;
                        g6bVar.b.z();
                        if (g6bVar.r.c > 0 && i8 < zf0Var.d.size()) {
                            ((r76) zf0Var.d.get(i8)).n = qm4Var.b;
                            zf0Var.z();
                            break;
                        }
                    } else {
                        gl.A3(qm4Var);
                        break;
                    }
                }
                break;
            case 25:
                m8b m8bVar = (m8b) this.c;
                b62 b62Var = (b62) this.b;
                j8b[] j8bVarArr = m8bVar.I;
                if (j8bVarArr != null && j8bVarArr.length != 0 && m8bVar.J != null && (j = m8bVar.j(m8bVar.o0, m8bVar.p0)) != null) {
                    b62Var.a(j);
                    break;
                }
                break;
            case 26:
                q9b q9bVar = (q9b) this.c;
                y7b y7bVar = (y7b) this.b;
                vx2.e().l(q9bVar.r.c2);
                vx2.e().n(y7bVar);
                break;
            case 27:
                tdb tdbVar = (tdb) this.c;
                pdb pdbVar = (pdb) this.b;
                hv3 hv3Var = tdbVar.P1;
                try {
                    charSequence = ((ClipboardManager) tdbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(tdbVar.getContext());
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                if (charSequence != null) {
                    hv3Var.d.setText(charSequence.toString());
                    gv3 gv3Var = hv3Var.d;
                    gv3Var.setSelection(0, gv3Var.getText().length());
                }
                pdbVar.run();
                break;
            case 28:
                vgb vgbVar = (vgb) this.c;
                new feb((Activity) this.b, vgbVar.c, true, vgbVar.y0, new gfb(vgbVar, (byte) 21), vgbVar.a).show();
                break;
            default:
                ((dl3) this.c).a((TLRPC.TL_payments_checkedGiftCode) this.b);
                break;
        }
    }

    public /* synthetic */ f29(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
