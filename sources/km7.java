// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km7 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ km7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x03d6, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L171;
     */
    @Override // pic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        float height;
        ArrayList<TLRPC.Document> arrayList;
        byte b = this.a;
        int i = 2;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                qm7 qm7Var = (qm7) obj2;
                qm7Var.a2 = (String) obj;
                y87 y87Var = qm7Var.k2;
                ol.r(y87Var);
                ol.e3(y87Var, 100L);
                break;
            case 1:
                nn7 nn7Var = (nn7) obj2;
                View view = (View) obj;
                wa waVar = nn7Var.b;
                if (view instanceof mn7) {
                    waVar.getClass();
                    int S = RecyclerView.S(view);
                    bec G = waVar.g3.G(S);
                    if (G != null) {
                        mn7 mn7Var = (mn7) view;
                        mn7Var.setPosition(nn7Var.c(S));
                        mn7Var.b(nn7Var.f == G.d, true);
                        boolean contains = nn7Var.e.contains(Integer.valueOf(G.d));
                        if (mn7Var.h != contains) {
                            mn7Var.h = contains;
                            mn7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 2:
                wa waVar2 = (wa) obj2;
                View view2 = (View) obj;
                if (view2 instanceof mn7) {
                    jgb jgbVar = (jgb) waVar2.o3;
                    jgbVar.b.getClass();
                    ((mn7) view2).setPosition(jgbVar.c(RecyclerView.S(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 3:
                tp7 tp7Var = (tp7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    tp7Var.y0();
                    break;
                }
                break;
            case 4:
                wq7 wq7Var = (wq7) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = wq7Var.d;
                if (!wq7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    wq7.r1(wq7Var.b[0]);
                    wq7Var.s1(true);
                    break;
                }
                break;
            case 5:
                ((View) obj2).invalidate();
                break;
            case 6:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    sx7.s(2131749549, tL_starGiftUnique);
                    break;
                }
                break;
            case 7:
                ((a61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 8:
                rgb rgbVar = (rgb) ((b28) obj2);
                nhb nhbVar = rgbVar.y2;
                nhbVar.Y0.p((s87) obj);
                vdb vdbVar = nhbVar.L1;
                if (vdbVar != null && nhbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(vdbVar.y);
                    boolean z = !isEmpty;
                    ((rk8) nhbVar.k1.c).a(!nhbVar.Y0.j(), false);
                    nhbVar.k1.setVisibility(0);
                    nhbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new q88((byte) 21, (Object) rgbVar, z)).start();
                }
                if (nhbVar.B0.i()) {
                    ArrayList arrayList2 = nhbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r7 < size) {
                            Object obj3 = arrayList2.get(r7);
                            r7++;
                            vdb vdbVar2 = ((an2) obj3).n;
                            if (vdbVar2 != null && vdbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                nhbVar.l0(i, true, true);
                break;
            case 9:
                d48 d48Var = (d48) obj2;
                Integer num2 = (Integer) obj;
                FrameLayout frameLayout = d48Var.h;
                if (d48Var.getContext() != null) {
                    r7 = d48Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num2.intValue() - ol.n;
                    if (lka.p == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= ol.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((d48Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r7 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        j63 j63Var = j63.h;
                        duration.setInterpolator(j63Var).start();
                        d48Var.N.animate().alpha(intValue > ol.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(j63Var);
                        break;
                    }
                }
                break;
            case 10:
                z88 z88Var = (z88) obj2;
                View view3 = (View) obj;
                g98 g98Var = z88Var.q0;
                if (!(view3 instanceof c98)) {
                    if (!(view3 instanceof pqb)) {
                        if (!(view3 instanceof y88)) {
                            if (!(view3 instanceof fj5)) {
                                if (!(view3 instanceof m88)) {
                                    if (!(view3 instanceof f98)) {
                                        if (view3 instanceof x88) {
                                            ((x88) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        z88Var.l((f98) view3);
                                        break;
                                    }
                                } else {
                                    ((m88) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(g98Var.getThemedColor(wtb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(g98Var.getThemedColor(wtb.d6));
                            ((y88) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(g98Var.getThemedColor(wtb.d6));
                        ((pqb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(g98Var.getThemedColor(wtb.d6));
                    ((c98) view3).updateColors();
                    break;
                }
                break;
            case 11:
                ((u88) obj2).b((Canvas) obj);
                break;
            case 12:
                ((x88) obj2).c.d();
                break;
            case 13:
                gib gibVar = (gib) obj2;
                gibVar.k1 = false;
                gibVar.U();
                break;
            case 14:
                qc8 qc8Var = (qc8) obj2;
                qc8Var.A1.b(qc8Var.D1, true, 0, ((Long) obj).longValue());
                qc8Var.dismiss();
                break;
            case 15:
                cm8 cm8Var = (cm8) obj2;
                em8 em8Var = (em8) obj;
                cm8Var.h = em8Var;
                cm8Var.c.a(em8Var, true);
                ol.e3(new qj8(cm8Var, (byte) 3), 200L);
                break;
            case 16:
                ((is1) obj2).D(((Integer) obj).intValue());
                break;
            case 17:
                no8 no8Var = (no8) obj2;
                no8Var.r = ((Integer) obj).intValue();
                View I1 = no8Var.d.I1(4);
                if (I1 instanceof frb) {
                    frb frbVar = (frb) I1;
                    if (frbVar.getFixedSize() <= 0 && no8Var.r > 0) {
                        frbVar.setText(no8Var.a0());
                        no8Var.Z(true);
                        break;
                    }
                }
                no8Var.d.g3.O(true);
                no8Var.Z(true);
                break;
            case 18:
                udb udbVar = (udb) obj;
                kkc kkcVar = ((sr8) obj2).n;
                if (kkcVar != null) {
                    kkcVar.setHDRInfo(udbVar);
                    break;
                }
                break;
            case 19:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.F0(true);
                break;
            case 20:
                ma6[] ma6VarArr = (ma6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.Z6;
                ViewPropertyAnimator scaleY = ma6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                j63 j63Var2 = j63.h;
                np8.t(scaleY, j63Var2, 600L);
                ma6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(j63Var2).setDuration(600L).start();
                break;
            case 21:
                l49 l49Var = (l49) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (l49Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        l49Var.G = true;
                    } else {
                        l49Var.E = tL_messages_stickerSet;
                    }
                    l49Var.e();
                    break;
                }
                break;
            case 22:
                f59 f59Var = (f59) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                p59 p59Var = f59Var.b;
                if (!f59Var.F && tL_exportedContactToken != null) {
                    f59Var.r = tL_exportedContactToken;
                    f59Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = f59Var.c.b;
                    if (!TextUtils.equals(p59Var.f, str2) || p59Var.h) {
                        p59Var.f = str2;
                        p59Var.h = false;
                        p59Var.I5 = null;
                        p59Var.J5 = 0;
                    }
                    if (!TextUtils.equals(p59Var.d, str)) {
                        p59Var.d = str;
                        Utilities.e.c(new yo3(str, new h59(p59Var, str, (byte) 0)));
                    }
                    p59Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 23:
                p59 p59Var2 = (p59) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    p59Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                p59Var2.invalidate();
                break;
            case 24:
                g69 g69Var = (g69) obj2;
                g69Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", g69Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                bw1 bw1Var = new bw1(bundle);
                bw1Var.ba = true;
                g69Var.presentFragment(bw1Var);
                break;
            case 25:
                ol.u1((n52) obj2);
                ol.e3((Runnable) obj, 80L);
                break;
            case 26:
                r69 r69Var = (r69) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = r69Var.L;
                if (!r69Var.U) {
                    r69Var.J = bitmap;
                    Bitmap bitmap2 = r69Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    r69Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    r69Var.M = paint;
                    paint.setShader(r69Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    ol.i(colorMatrix, wtb.I.o() ? 0.08f : 1.25f);
                    ol.h(colorMatrix, wtb.I.o() ? 0.02f : -0.15f);
                    r69Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    r69Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    r69Var.J.recycle();
                    break;
                }
            case 27:
                ra9 ra9Var = (ra9) obj2;
                ra9Var.R1.setLoading(false);
                vn0.j(ra9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 28:
                ((Boolean) obj).getClass();
                ti9 ti9Var = ((vi9) obj2).d;
                if (ti9Var != null) {
                    ti9Var.run();
                    break;
                }
                break;
            default:
                ((gm9) obj2).Q.X1((TL_iv.RichMessage) obj);
                break;
        }
    }
}
