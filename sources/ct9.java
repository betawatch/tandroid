// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ct9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ct9(u6a u6aVar, String str, String str2, String str3, ArrayList arrayList, x1b x1bVar) {
        this.a = (byte) 4;
        this.b = u6aVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = x1bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        csb csbVar;
        e T;
        String str;
        byte b = 7;
        long j = 0;
        byte b2 = 5;
        qnc qncVar = null;
        byte b3 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ht9 ht9Var = (ht9) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                dt9 dt9Var = (dt9) this.h;
                ht9Var.k = false;
                ht9Var.l = true;
                int i4 = ht9Var.a;
                rd7.w1(i4).o4(arrayList, true);
                rd7.w1(i4).h4(arrayList2, true);
                en.g(i4).d(arrayList3);
                ArrayList arrayList5 = ht9Var.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                ht9Var.l();
                if (!ht9Var.m) {
                    dt9Var.run();
                    break;
                }
                break;
            case 1:
                ht9 ht9Var2 = (ht9) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                ArrayList arrayList9 = (ArrayList) this.f;
                xj6 xj6Var = (xj6) this.h;
                ArrayList arrayList10 = ht9Var2.c;
                ArrayList arrayList11 = ht9Var2.i;
                int i5 = ht9Var2.a;
                rd7.w1(i5).o4(arrayList6, true);
                rd7.w1(i5).h4(arrayList7, true);
                en.g(i5).d(arrayList8);
                for (int i6 = 0; i6 < arrayList9.size(); i6++) {
                    ht9Var2.i(((Long) arrayList9.get(i6)).longValue());
                }
                for (int i7 = 0; i7 < xj6Var.m(); i7++) {
                    long j2 = xj6Var.j(i7);
                    n57 n57Var = new n57(ht9Var2.a, (a9c) xj6Var.n(i7), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i8 = 0; i8 < arrayList11.size(); i8++) {
                        gt9 gt9Var = (gt9) arrayList11.get(i8);
                        if (gt9Var.a == j2) {
                            gt9Var.c = n57Var.j1();
                            gt9Var.d = n57Var;
                        }
                    }
                    for (int i9 = 0; i9 < arrayList10.size(); i9++) {
                        gt9 gt9Var2 = (gt9) arrayList10.get(i9);
                        if (gt9Var2.a == j2) {
                            gt9Var2.c = n57Var.j1();
                            gt9Var2.d = n57Var;
                        }
                    }
                }
                ht9Var2.k();
                break;
            case 2:
                jx9 jx9Var = (jx9) this.b;
                Activity activity = (Activity) this.c;
                bf bfVar = (bf) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                w8d w8dVar = (w8d) this.h;
                jx9Var.n = false;
                if (!activity.isFinishing()) {
                    try {
                        bfVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        xc4.g(e, true);
                    }
                }
                i = 1;
                eub eubVar = (eub) tLObject;
                eubVar.user_id = eubVar.participant_id;
                eubVar.seq_in = -2;
                eubVar.seq_out = i;
                eubVar.a_or_b = bArr;
                jx9Var.getMessagesController().k4(eubVar, false);
                yrb yrbVar = new yrb();
                yrbVar.id = pth.E(eubVar.id);
                yrbVar.unread_count = 0;
                yrbVar.top_message = 0;
                yrbVar.last_message_date = jx9Var.getConnectionsManager().getCurrentTime();
                jx9Var.getMessagesController().W.k(yrbVar.id, yrbVar);
                jx9Var.getMessagesController().y.add(yrbVar);
                jx9Var.getMessagesController().m5(null);
                hg7 messagesStorage = jx9Var.getMessagesStorage();
                messagesStorage.a.b(new az6(messagesStorage, eubVar, w8dVar, yrbVar, (byte) 11));
                jx9Var.getNotificationCenter().k(3, new Object[0]);
                jx9Var.getNotificationCenter().k(40, eubVar);
                Utilities.d.b(new vf9(jx9Var, (byte) 23));
                break;
            case 3:
                final m1a m1aVar = (m1a) this.b;
                bvb bvbVar = (bvb) this.c;
                yyb yybVar = (yyb) this.d;
                w8d w8dVar2 = (w8d) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                o2e o2eVar = (o2e) this.h;
                if (bvbVar != null) {
                    if (m1aVar.d2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(bvbVar.text)) {
                            if (yybVar == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m1aVar.d2);
                                alertDialog$Builder.a.V = md6.M0(lc2.V(m1aVar.R1) ? 2131751245 : 2131751238, null);
                                alertDialog$Builder.a.X = pm.X2(md6.a0(null, null, 2131751215, m1aVar.R1.title, hif.k(w8dVar2, true)));
                                alertDialog$Builder.j(md6.M0(2131751219, null), new qo9(m1aVar, w8dVar2, b));
                                String M0 = md6.M0(2131752532, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new te() { // from class: i1a
                                    @Override // te
                                    public final void r(bf bfVar2, int i10) {
                                        byte b4 = objArr;
                                        m1a m1aVar2 = m1aVar;
                                        switch (b4) {
                                            case 0:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    m1aVar2.dismiss();
                                                    T2.presentFragment(new mef(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(bvbVar.text) && !bvbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !bvbVar.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(bvbVar.text)) {
                                ConnectionsManager.getInstance(m1aVar.a).sendRequest(new ywd(), new k58((Object) m1aVar, (Object) twoStepVerificationActivity, (Object) w8dVar2, (byte) 10), 8);
                                break;
                            } else if (bvbVar.text.equals("CHANNELS_TOO_MUCH")) {
                                if (m1aVar.d2 != null && !yhf.h(l5.a(m1aVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new u56(5, m1aVar.a, null, m1aVar.d2, T2);
                                        break;
                                    }
                                } else {
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        m1aVar.dismiss();
                                        T3.presentFragment(new e4f(1));
                                        break;
                                    }
                                }
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.B0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e T4 = LaunchActivity.T();
                                if (T4 != null) {
                                    sk.e0(bvbVar, T4, lc2.V(m1aVar.R1), lc2.Y(m1aVar.R1), o2eVar);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(m1aVar.d2);
                            alertDialog$Builder2.a.V = md6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(m1aVar.d2);
                            linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(m1aVar.d2);
                            int i10 = eve.d5;
                            fwe.X(textView, i10, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((md6.a0 ? 5 : 3) | 48);
                            if (lc2.V(m1aVar.R1)) {
                                s98.p(null, null, 2131751206, new Object[]{hif.k(w8dVar2, true)}, textView);
                            } else {
                                s98.p(null, null, 2131751224, new Object[]{hif.k(w8dVar2, true)}, textView);
                            }
                            linearLayout.addView(textView, f2i.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(m1aVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(m1aVar.d2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            fwe.s(imageView, i10, null, mode);
                            TextView textView2 = new TextView(m1aVar.d2);
                            fwe.X(textView2, i10, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((md6.a0 ? 5 : 3) | 48);
                            textView2.setText(pm.X2(md6.M0(2131751223, null)));
                            if (md6.a0) {
                                linearLayout2.addView(textView2, f2i.o(-1, -2));
                                linearLayout2.addView(imageView, f2i.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, f2i.o(-2, -2));
                                linearLayout2.addView(textView2, f2i.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(m1aVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(m1aVar.d2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
                            fwe.s(imageView2, i10, null, mode);
                            TextView textView3 = new TextView(m1aVar.d2);
                            fwe.X(textView3, i10, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((md6.a0 ? 5 : 3) | 48);
                            textView3.setText(pm.X2(md6.M0(2131751222, null)));
                            if (md6.a0) {
                                linearLayout3.addView(textView3, f2i.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, f2i.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, f2i.o(-2, -2));
                                linearLayout3.addView(textView3, f2i.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(bvbVar.text)) {
                                final byte b4 = 1;
                                alertDialog$Builder2.j(md6.M0(2131751214, null), new te() { // from class: i1a
                                    @Override // te
                                    public final void r(bf bfVar2, int i102) {
                                        byte b42 = b4;
                                        m1a m1aVar2 = m1aVar;
                                        switch (b42) {
                                            case 0:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    m1aVar2.dismiss();
                                                    T22.presentFragment(new mef(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b5 = 2;
                                alertDialog$Builder2.g(md6.M0(2131752532, null), new te() { // from class: i1a
                                    @Override // te
                                    public final void r(bf bfVar2, int i102) {
                                        byte b42 = b5;
                                        m1a m1aVar2 = m1aVar;
                                        switch (b42) {
                                            case 0:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    m1aVar2.dismiss();
                                                    T22.presentFragment(new mef(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(m1aVar.d2);
                                fwe.X(textView4, i10, null);
                                textView4.setTextSize(1, 16.0f);
                                s98.o(textView4, (md6.a0 ? i2 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b6 = 3;
                                alertDialog$Builder2.g(md6.M0(2131747363, null), new te() { // from class: i1a
                                    @Override // te
                                    public final void r(bf bfVar2, int i102) {
                                        byte b42 = b6;
                                        m1a m1aVar2 = m1aVar;
                                        switch (b42) {
                                            case 0:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    m1aVar2.dismiss();
                                                    T22.presentFragment(new mef(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                m1aVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            }
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                } else if (yybVar != null) {
                    ze zeVar = m1aVar.T1;
                    if (zeVar != null) {
                        zeVar.run();
                    }
                    m1aVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 4:
                u6a u6aVar = (u6a) this.b;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList12 = (ArrayList) this.c;
                x1b x1bVar = (x1b) this.h;
                p6a p6aVar = new p6a(u6aVar);
                p6aVar.f = str2;
                p6aVar.e = str3;
                p6aVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList12.size();
                while (i3 < size) {
                    o6a o6aVar = (o6a) arrayList12.get(i3);
                    File file = new File(o6aVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            p6aVar.h += length;
                            p6aVar.d.add(o6aVar);
                            p6aVar.a.put(o6aVar.a, o6aVar);
                            hashMap.put(o6aVar.a, p6aVar);
                            i3++;
                            j = 0;
                        }
                    }
                    if (i3 == 0) {
                        pm.h3(new j1a(x1bVar, b));
                        break;
                    } else {
                        i3++;
                        j = 0;
                    }
                }
                pm.h3(new wf7(u6aVar, p6aVar, hashMap, str3, x1bVar, (byte) 25));
                break;
            case 5:
                u6a u6aVar2 = (u6a) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                n57 n57Var2 = (n57) this.d;
                File file2 = (File) this.e;
                k6a k6aVar = (k6a) this.f;
                String str5 = (String) this.h;
                if (tL_photo != null) {
                    a9c a9cVar = n57Var2.k;
                    a9cVar.media.photo = tL_photo;
                    a9cVar.attachPath = file2.toString();
                    ArrayList arrayList13 = new ArrayList();
                    arrayList13.add(n57Var2.k);
                    u6aVar2.getMessagesStorage().p1(arrayList13, false, true, false, 0, false, n57Var2.r1 ? 1 : 0, 0L);
                    u6aVar2.getNotificationCenter().k(51, n57Var2.k);
                    k6aVar.g = (qnc) b50.g(1, tL_photo.sizes);
                    k6aVar.h = tL_photo;
                    k6aVar.l = null;
                    if (k6aVar.e == 4) {
                        k6aVar.p = true;
                        u6aVar2.L(k6aVar, k6aVar.x.indexOf(n57Var2));
                        break;
                    } else {
                        u6aVar2.L(k6aVar, -1);
                        break;
                    }
                } else {
                    if (i21.a) {
                        StringBuilder p = qm8.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        xc4.d(p.toString());
                    }
                    k6aVar.c();
                    break;
                }
            case 6:
                u6a u6aVar3 = (u6a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                c1c c1cVar = (c1c) this.d;
                k6a k6aVar2 = (k6a) this.e;
                String str6 = (String) this.f;
                n57 n57Var3 = (n57) this.h;
                if (tLObject2 instanceof zec) {
                    TLRPC.Photo photo = ((zec) tLObject2).photo;
                    h3c h3cVar = new h3c((byte) 0);
                    h3cVar.id = photo.id;
                    h3cVar.access_hash = photo.access_hash;
                    h3cVar.file_reference = photo.file_reference;
                    if (c1cVar instanceof w1c) {
                        c1cVar.video_cover = h3cVar;
                    } else if (c1cVar instanceof f1c) {
                        c1cVar.video_cover = h3cVar;
                    }
                    k6aVar2.j = null;
                    k6aVar2.i = null;
                    HashMap hashMap2 = k6aVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = k6aVar2.x.indexOf(n57Var3);
                    ArrayList arrayList14 = k6aVar2.A;
                    if (arrayList14 != null && indexOf >= 0 && indexOf < arrayList14.size()) {
                        c1c c1cVar2 = (c1c) k6aVar2.A.get(indexOf);
                        if (c1cVar2 instanceof w1c) {
                            c1cVar2.video_cover = h3cVar;
                        }
                    }
                    HashMap hashMap3 = k6aVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            qncVar = (qnc) k6aVar2.E.get(str6 + "_t");
                        }
                    }
                    k6aVar2.g = qncVar;
                    if (c1cVar.thumb == null && qncVar != null && qncVar.location != null) {
                        k6aVar2.p = true;
                        u6aVar3.L(k6aVar2, indexOf);
                        break;
                    } else {
                        u6aVar3.s0(k6aVar2, false);
                        break;
                    }
                } else {
                    k6aVar2.c();
                    break;
                }
            case 7:
                bta btaVar = (bta) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                mz4[] mz4VarArr = (mz4[]) this.d;
                Long l = (Long) this.e;
                y9a y9aVar = (y9a) this.f;
                bvb bvbVar2 = (bvb) this.h;
                if (tLObject3 instanceof pud) {
                    pud pudVar = (pud) tLObject3;
                    rd7.w1(btaVar.a).o4(pudVar.users, false);
                    rd7.w1(btaVar.a).h4(pudVar.chats, false);
                    x8d x8dVar = pudVar.full_user;
                    if (x8dVar != null && (csbVar = x8dVar.disallowed_stargifts) != null && csbVar.disallow_unique_stargifts) {
                        b50.w(md6.a0(null, null, 2131743093, pth.s(l.longValue())), new d41(mz4VarArr[0].c, btaVar.K0), R.raw.error, 36);
                        break;
                    } else {
                        y9aVar.run();
                        break;
                    }
                } else {
                    w31 Z = btaVar.j().Z(bvbVar2);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 8:
                final bta btaVar2 = (bta) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final kxc kxcVar = (kxc) this.e;
                final w0c w0cVar = (w0c) this.f;
                bvb bvbVar3 = (bvb) this.h;
                btaVar2.getClass();
                if (tLObject4 instanceof mqd) {
                    final mqd mqdVar = (mqd) tLObject4;
                    ArrayList<d8c> arrayList15 = mqdVar.invoice.prices;
                    int size2 = arrayList15.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        d8c d8cVar = arrayList15.get(i11);
                        i11++;
                        j += d8cVar.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(btaVar2.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
                    TextView b7 = wdi.b(btaVar2.getContext(), 16.0f, eve.d5, false, null);
                    b7.setText(md6.M0(2131749918, null));
                    linearLayout4.addView(b7, f2i.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    rqe rqeVar = new rqe(btaVar2.getContext(), btaVar2.K0);
                    pqe b8 = rqeVar.b(charSequence);
                    b8.setFilled(true);
                    coa coaVar = (coa) b8.getChildAt(0);
                    coaVar.setTextSize(1, 12.0f);
                    coaVar.setGravity(17);
                    linearLayout4.addView(rqeVar, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, btaVar2.K0, btaVar2.getContext());
                    alertDialog$Builder3.a.V = md6.M0(2131749917, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(md6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(oxa.c1(md6.a0(null, null, 2131749919, Integer.valueOf((int) j))), new te() { // from class: yqa
                        @Override // te
                        public final void r(bf bfVar2, int i12) {
                            bta btaVar3 = bta.this;
                            btaVar3.getClass();
                            o11 h = bfVar2.h(-1, true, true);
                            h.d();
                            fje fjeVar = new fje();
                            fjeVar.form_id = mqdVar.form_id;
                            fjeVar.invoice = w0cVar;
                            ConnectionsManager.getInstance(btaVar3.a).sendRequest(fjeVar, new fi3(btaVar3, h, bfVar2, kxcVar, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (bvbVar3 != null) {
                    btaVar2.j().f0(bvbVar3, false);
                    break;
                }
                break;
            case 9:
                nva nvaVar = (nva) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                n57 n57Var4 = (n57) this.d;
                p0c p0cVar = (p0c) this.e;
                ko1 ko1Var = (ko1) this.f;
                bvb bvbVar4 = (bvb) this.h;
                if (tLObject5 instanceof pqd) {
                    nvaVar.X(n57Var4, p0cVar, (pqd) tLObject5, ko1Var, null);
                } else {
                    nva.c(bvbVar4 == null ? "NO_PAYMENT_FORM" : bvbVar4.text);
                }
                ko1Var.run();
                break;
            case 10:
                nva nvaVar2 = (nva) this.b;
                List list = (List) this.c;
                de2 de2Var = (de2) this.d;
                y5c y5cVar = (y5c) this.e;
                yj0 yj0Var = (yj0) this.f;
                Activity activity2 = (Activity) this.h;
                if (list.isEmpty()) {
                    pm.h3(new aua(de2Var, null == true ? 1 : 0));
                    break;
                } else {
                    wq8 wq8Var = (wq8) list.get(0);
                    if (wq8Var.a() == null) {
                        pm.h3(new aua(de2Var, b3));
                        break;
                    } else {
                        xge xgeVar = new xge();
                        xgeVar.purpose = y5cVar;
                        ConnectionsManager.getInstance(nvaVar2.a).sendRequest(xgeVar, new yo0(wq8Var, yj0Var, (qjf) de2Var, activity2, (r5c) y5cVar, list, (byte) 5));
                        break;
                    }
                }
            case 11:
                nva nvaVar3 = (nva) this.b;
                boolean[] zArr = (boolean[]) this.c;
                n57 n57Var5 = (n57) this.d;
                n0c n0cVar = (n0c) this.e;
                pqd pqdVar = (pqd) this.f;
                xjf xjfVar = (xjf) this.h;
                zArr[0] = true;
                nvaVar3.Y(n57Var5, n0cVar, pqdVar, new h62(xjfVar, b2));
                break;
            case 12:
                nva nvaVar4 = (nva) this.b;
                Runnable runnable = (Runnable) this.c;
                n57 n57Var6 = (n57) this.d;
                n0c n0cVar2 = (n0c) this.e;
                pqd pqdVar2 = (pqd) this.f;
                xjf xjfVar2 = (xjf) this.h;
                if (nvaVar4.e) {
                    nvaVar4.X(n57Var6, n0cVar2, pqdVar2, runnable, xjfVar2);
                    break;
                } else {
                    nva.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 13:
                dva dvaVar = (dva) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                hxc hxcVar = (hxc) this.d;
                eva evaVar = (eva) this.e;
                xjf xjfVar3 = (xjf) this.f;
                bvb bvbVar5 = (bvb) this.h;
                long j4 = dvaVar.b;
                int i12 = dvaVar.a;
                HashMap hashMap4 = dvaVar.h;
                ArrayList arrayList16 = dvaVar.e;
                dvaVar.k = false;
                if (tLObject6 instanceof hxc) {
                    hxc hxcVar2 = (hxc) tLObject6;
                    arrayList16.remove(hxcVar);
                    arrayList16.add(hxcVar2);
                    hashMap4.remove(-1);
                    int i13 = hxcVar2.collection_id;
                    evaVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), evaVar);
                    dvaVar.j();
                    jq7.f(i12).k(jq7.N3, Long.valueOf(j4), dvaVar);
                    xjfVar3.a(hxcVar2);
                    break;
                } else {
                    if (bvbVar5 != null && (T = LaunchActivity.T()) != null) {
                        d41.b0(T).f0(bvbVar5, false);
                    }
                    arrayList16.remove(hxcVar);
                    hashMap4.remove(-1);
                    dvaVar.j();
                    jq7.f(i12).k(jq7.N3, Long.valueOf(j4), dvaVar);
                    break;
                }
            case 14:
                i2b i2bVar = (i2b) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if (!(tLObject7 instanceof ctd) || (str = ((ctd) tLObject7).short_name) == null) {
                    b3 = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    i2bVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), pm.M(4.0f), 0, 0);
                if (b3 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 15:
                g3b g3bVar = (g3b) this.b;
                ArrayList arrayList17 = (ArrayList) this.c;
                ArrayList arrayList18 = (ArrayList) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                ArrayList arrayList20 = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) g3bVar.e);
                sb.append("{");
                sb.append(g3bVar.d);
                sb.append("} preloadCache {");
                sb.append(o3b.k0(arrayList17));
                s98.q("}", sb);
                ArrayList arrayList21 = g3bVar.g;
                arrayList21.clear();
                arrayList21.addAll(arrayList18);
                g3bVar.t = false;
                int i14 = g3bVar.c;
                rd7.w1(i14).o4(arrayList19, true);
                rd7.w1(i14).h4(arrayList20, true);
                if (g3bVar.v) {
                    g3bVar.v = false;
                    g3bVar.y = null;
                    g3bVar.j();
                    break;
                } else {
                    g3bVar.m.addAll(hashSet);
                    g3bVar.k.clear();
                    for (int i15 = 0; i15 < arrayList17.size(); i15++) {
                        g3bVar.t((n57) arrayList17.get(i15), true);
                    }
                    g3bVar.d(false);
                    f3b f3bVar = g3bVar.y;
                    if (f3bVar != null) {
                        f3bVar.a(0);
                        g3bVar.y = null;
                    }
                    jq7.f(i14).k(jq7.G5, g3bVar);
                    break;
                }
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                break;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (d85) this.d, (String) this.e, (d85) this.f, (qjf) this.h);
                break;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (qjf) this.h);
                break;
            default:
                int[] iArr2 = (int[]) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                rd7 rd7Var = (rd7) this.d;
                w8d[] w8dVarArr = (w8d[]) this.e;
                u5g u5gVar = (u5g) this.f;
                w42 w42Var = (w42) this.h;
                iArr2[0] = 0;
                if (tLObject8 instanceof mid) {
                    mid midVar = (mid) tLObject8;
                    rd7Var.o4(midVar.users, false);
                    rd7Var.h4(midVar.chats, false);
                    w8d b22 = rd7Var.b2(Long.valueOf(pth.n(midVar.peer)));
                    w8dVarArr[0] = b22;
                    if (b22 != null) {
                        u5gVar.run();
                        break;
                    }
                }
                w42Var.a(null);
                break;
        }
    }

    public /* synthetic */ ct9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
