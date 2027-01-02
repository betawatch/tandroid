// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe2 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fe2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xjf
    public final void a(Object obj) {
        sec secVar;
        jgf jgfVar;
        int[] iArr;
        String str;
        bib bibVar;
        jgf jgfVar2;
        byte b = this.a;
        String str2 = "";
        boolean z = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                le2 le2Var = (le2) obj2;
                List<lob> list = (List) obj;
                if (list != null) {
                    for (lob lobVar : list) {
                        le2Var.e.put(lobVar.gift.slug, new oz3(le2Var.currentAccount, lobVar));
                    }
                    break;
                }
                break;
            case 1:
                y7 y7Var = (y7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = y7Var.J;
                y7Var.d0 = false;
                y7Var.f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                y7Var.h = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = y7Var.n;
                if (matrix == null) {
                    y7Var.n = new Matrix();
                } else {
                    matrix.reset();
                }
                y7Var.n.postScale(8.0f, 8.0f);
                Matrix matrix2 = y7Var.n;
                int[] iArr2 = y7Var.r;
                matrix2.postTranslate(-iArr2[0], -iArr2[1]);
                y7Var.h.setLocalMatrix(y7Var.n);
                paint.setShader(y7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y7Var.invalidate();
                break;
            case 2:
                ((ze) obj2).run();
                break;
            case 3:
                ((wx) obj2).O.s0 = ((Integer) obj).intValue() - pm.n > pm.M(20.0f);
                break;
            case 4:
                HashMap hashMap = ((bo0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 5:
                n57 n57Var = (n57) obj2;
                jqd jqdVar = (jqd) obj;
                fec fecVar = n57Var.k.media;
                if (fecVar instanceof tec) {
                    tec tecVar = (tec) fecVar;
                    secVar = new sec();
                    secVar.prize_description = tecVar.prize_description;
                    secVar.months = tecVar.months;
                    secVar.quantity = tecVar.winners_count + tecVar.unclaimed_count;
                    secVar.only_new_subscribers = tecVar.only_new_subscribers;
                    secVar.until_date = tecVar.until_date;
                    if ((tecVar.flags & 32) != 0) {
                        secVar.flags |= 32;
                        secVar.stars = tecVar.stars;
                    }
                } else {
                    secVar = (sec) fecVar;
                }
                sec secVar2 = secVar;
                long j = n57Var.k.date * 1000;
                e R = LaunchActivity.R();
                if (R != null) {
                    String b2 = q3h.b(n57Var);
                    jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(-n57Var.d1()));
                    boolean z2 = O0 != null && lc2.V(O0);
                    e31 e31Var = new e31(R.getParentActivity(), R.getResourceProvider());
                    if (jqdVar instanceof lqd) {
                        e31Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                        e31Var.b.setText(md6.M0(2131753326, null));
                    } else if (jqdVar instanceof kqd) {
                        if (((kqd) jqdVar).participating) {
                            e31Var.g(R.raw.forward, 30, 30, new String[0]);
                            e31Var.b.setText(md6.M0(2131753324, null));
                        } else {
                            e31Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                            e31Var.b.setText(md6.M0(2131753325, null));
                        }
                    }
                    e31Var.b.setSingleLine(false);
                    e31Var.b.setMaxLines(2);
                    u31 u31Var = new u31(R.getResourceProvider(), R.getParentActivity(), true);
                    u31Var.e(md6.M0(2131748646, null));
                    u31Var.b = new fb7(jqdVar, z2, b2, j, secVar2, R);
                    e31Var.setButton(u31Var);
                    w31.g(R, e31Var, 2750).j();
                    break;
                }
                break;
            case 6:
                gq0 gq0Var = (gq0) obj2;
                ArrayList arrayList = gq0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                ogf ogfVar = gq0Var.a;
                if (ogfVar != null && (jgfVar = ogfVar.j3) != null) {
                    jgfVar.O(true);
                    break;
                }
                break;
            case 7:
                rs0 rs0Var = (rs0) obj2;
                String str3 = (String) obj;
                ArrayList arrayList2 = rs0Var.h;
                if (!arrayList2.contains(str3)) {
                    arrayList2.add(str3);
                    rs0Var.i(true);
                }
                pm.i3(new d20(rs0Var, str3, (byte) 18), 120L);
                break;
            case 8:
                ow0 ow0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str4 = str2;
                if (!((Boolean) obj).booleanValue()) {
                    str4 = "'abort'";
                }
                sb.append(str4);
                sb.append(")");
                ow0Var.c(sb.toString());
                break;
            case 9:
                g51 g51Var = (g51) obj2;
                boolean z3 = ((Integer) obj).intValue() > pm.M(20.0f);
                if (g51Var.J != z3) {
                    g51Var.J = z3;
                    if (!z3) {
                        g51Var.a.E0(0);
                        break;
                    }
                }
                break;
            case 10:
                ((kc1) obj2).x(((Integer) obj).intValue());
                break;
            case 11:
                CharSequence charSequence = (CharSequence) obj;
                fc1 fc1Var = ((oc1) obj2).f;
                fc1Var.setText(charSequence);
                fc1Var.A(charSequence.length(), charSequence.length());
                break;
            case 12:
                ((ad1) obj2).O(((Long) obj).longValue());
                break;
            case 13:
                pm.h3(new k11((mh1) obj2, (usd) obj, (byte) 25));
                break;
            case 14:
                pm.h3(new qi1((zj1) obj2, (usd) obj, z ? 1 : 0));
                break;
            case 15:
                mi4 mi4Var = (mi4) obj2;
                rwf rwfVar = (rwf) obj;
                float f = ChatActivityEnterView.s9;
                if (rwfVar != null) {
                    str = rwfVar.a;
                    iArr = rwfVar.b;
                } else {
                    iArr = null;
                    str = null;
                }
                if (!mi4Var.b) {
                    mi4Var.b = true;
                    mi4Var.c = str;
                    mi4Var.e = iArr;
                    x65 x65Var = (x65) mi4Var.d;
                    mi4Var.d = null;
                    if (x65Var != null) {
                        x65Var.run();
                        break;
                    }
                }
                break;
            case 16:
                ((wwf) obj2).setEditMenuProgress(((Float) obj).floatValue());
                break;
            case 17:
                ((owf) obj2).a((jm3) obj);
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((p52) obj2).y;
                chatAttachAlertPhotoLayout.Q0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                break;
            case 19:
                pm.e0(((x62) obj2).O, new rn0((byte) 6));
                break;
            case 20:
                gi9 gi9Var = (gi9) obj2;
                prc prcVar = (prc) obj;
                int i = gi9Var.b;
                int i2 = gi9Var.a;
                ni9 ni9Var = gi9Var.e;
                if (prcVar != null) {
                    ArrayList arrayList3 = ni9Var.w3;
                    ArrayList arrayList4 = ni9Var.w3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        gh9 gh9Var = ni9Var.U3;
                        if (gh9Var != null) {
                            gh9Var.d();
                        }
                        di9 di9Var = ni9Var.y3;
                        if (di9Var != null) {
                            di9Var.e(false);
                        }
                        em0 em0Var = (em0) arrayList4.get(i2);
                        em0 em0Var2 = (em0) arrayList4.get(i);
                        String Y4 = ni9.F3(em0Var.b) ? ni9Var.Y4(em0Var) : "";
                        CharSequence charSequence2 = str2;
                        if (ni9.F3(em0Var2.b)) {
                            charSequence2 = ni9Var.Y4(em0Var2);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Y4.subSequence(0, Math.max(0, Math.min(gi9Var.c, Y4.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence2.subSequence(Math.max(0, Math.min(gi9Var.d, charSequence2.length())), charSequence2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        ni9.b3(arrayList5, prcVar.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            akc akcVar = new akc();
                            wl9.b(akcVar, spannableStringBuilder3);
                            arrayList5.add(new em0(akcVar, em0Var.c, em0Var.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                em0 em0Var3 = (em0) arrayList5.get(0);
                                if (ni9.F3(em0Var3.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) wl9.z(em0Var3.b));
                                    wl9.b(em0Var3.b, spannableStringBuilder4);
                                } else {
                                    akc akcVar2 = new akc();
                                    wl9.b(akcVar2, spannableStringBuilder);
                                    arrayList5.add(0, new em0(akcVar2, em0Var.c, em0Var.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                em0 em0Var4 = (em0) b50.g(1, arrayList5);
                                if (ni9.F3(em0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(wl9.z(em0Var4.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    wl9.b(em0Var4.b, spannableStringBuilder5);
                                } else {
                                    akc akcVar3 = new akc();
                                    wl9.b(akcVar3, spannableStringBuilder2);
                                    arrayList5.add(new em0(akcVar3, em0Var2.c, em0Var2.d));
                                }
                            }
                        }
                        prc prcVar2 = ni9Var.v3;
                        if (prcVar2 == null) {
                            ni9Var.v3 = prcVar;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = prcVar.photos;
                            if (arrayList6 != null) {
                                prcVar2.photos.addAll(arrayList6);
                            }
                            ArrayList<dsb> arrayList7 = prcVar.documents;
                            if (arrayList7 != null) {
                                ni9Var.v3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            ni9Var.F4((em0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        ni9Var.C4();
                        ni9Var.j3.O(false);
                        gh9 gh9Var2 = ni9Var.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.h();
                        }
                        ni9Var.s3.onContentChanged();
                        ni9Var.post(new hf9(gi9Var, arrayList5.isEmpty() ? null : (em0) b50.g(1, arrayList5), (byte) 4));
                        break;
                    }
                }
                break;
            case 21:
                ((k72) ((t25) obj2).a).N.Z1((prc) obj);
                break;
            case 22:
                ((hd2) ((gd2) obj2).f).W = (String) obj;
                break;
            case 23:
                nf2 nf2Var = ((jf2) obj2).d;
                nf2Var.D1 = ((Integer) obj).intValue();
                pm.Z3(nf2Var.u0, nf2Var.c);
                break;
            case 24:
                ag2 ag2Var = (ag2) obj2;
                ded dedVar = (ded) obj;
                ag2Var.K = dedVar;
                npb npbVar = (dedVar == null || dedVar.connected_bots.isEmpty()) ? null : ag2Var.K.connected_bots.get(0);
                ag2Var.L = npbVar;
                ag2Var.Q = npbVar == null ? null : ag2Var.getMessagesController().b2(Long.valueOf(ag2Var.L.bot_id));
                npb npbVar2 = ag2Var.L;
                if (npbVar2 != null) {
                    bib bibVar2 = npbVar2.rights;
                    bibVar = new bib();
                    bibVar.reply = bibVar2.reply;
                    bibVar.read_messages = bibVar2.read_messages;
                    bibVar.delete_sent_messages = bibVar2.delete_sent_messages;
                    bibVar.delete_received_messages = bibVar2.delete_received_messages;
                    bibVar.edit_name = bibVar2.edit_name;
                    bibVar.edit_bio = bibVar2.edit_bio;
                    bibVar.edit_profile_photo = bibVar2.edit_profile_photo;
                    bibVar.edit_username = bibVar2.edit_username;
                    bibVar.view_gifts = bibVar2.view_gifts;
                    bibVar.sell_gifts = bibVar2.sell_gifts;
                    bibVar.change_gift_settings = bibVar2.change_gift_settings;
                    bibVar.transfer_and_upgrade_gifts = bibVar2.transfer_and_upgrade_gifts;
                    bibVar.transfer_stars = bibVar2.transfer_stars;
                    bibVar.manage_stories = bibVar2.manage_stories;
                } else {
                    bibVar = new bib();
                    bibVar.reply = true;
                    bibVar.read_messages = true;
                    bibVar.delete_sent_messages = true;
                    bibVar.delete_received_messages = true;
                }
                ag2Var.N = bibVar;
                npb npbVar3 = ag2Var.L;
                ag2Var.M = npbVar3 != null ? npbVar3.recipients.exclude_selected : true;
                t51 t51Var = ag2Var.w;
                if (t51Var != null) {
                    t51Var.i(npbVar3 != null ? npbVar3.recipients : null);
                }
                ogf ogfVar2 = ag2Var.c;
                if (ogfVar2 != null && (jgfVar2 = ogfVar2.j3) != null) {
                    jgfVar2.O(true);
                }
                ag2Var.g0(true);
                ag2Var.X = true;
                break;
            case 25:
                vk2 vk2Var = (vk2) obj2;
                vk2Var.n0.n.P = ((Float) obj).floatValue();
                uk2 uk2Var = vk2Var.n0;
                bx bxVar = uk2Var.d;
                if (bxVar != null) {
                    bxVar.setVolume(uk2Var.n.P);
                    break;
                }
                break;
            case 26:
                dn2 dn2Var = (dn2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = dn2Var.n;
                boolean z4 = arrayList9 == null || arrayList9.isEmpty();
                dn2Var.n = arrayList8;
                ogf ogfVar3 = dn2Var.f;
                if (ogfVar3 != null) {
                    ogfVar3.j3.O(z4);
                    break;
                }
                break;
            case 27:
                ((pt2) obj2).i0((wfb) obj);
                break;
            case 28:
                ((zx2) obj2).W0((Pair) obj);
                break;
            default:
                ((fg3) obj2).j0(true);
                break;
        }
    }
}
