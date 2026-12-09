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
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io7 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ io7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x03ec, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.L1.y) != false) goto L175;
     */
    @Override // glc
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
                po7 po7Var = (po7) obj2;
                po7Var.a2 = (String) obj;
                va7 va7Var = po7Var.k2;
                bm.r(va7Var);
                bm.g3(va7Var, 100L);
                break;
            case 1:
                mp7 mp7Var = (mp7) obj2;
                View view = (View) obj;
                za zaVar = mp7Var.b;
                if (view instanceof lp7) {
                    zaVar.getClass();
                    int S = RecyclerView.S(view);
                    sgc G = zaVar.h3.G(S);
                    if (G != null) {
                        lp7 lp7Var = (lp7) view;
                        lp7Var.setPosition(mp7Var.c(S));
                        lp7Var.b(mp7Var.f == G.d, true);
                        boolean contains = mp7Var.e.contains(Integer.valueOf(G.d));
                        if (lp7Var.h != contains) {
                            lp7Var.h = contains;
                            lp7Var.invalidate();
                        }
                        view.setPressed(false);
                        break;
                    }
                }
                break;
            case 2:
                za zaVar2 = (za) obj2;
                View view2 = (View) obj;
                if (view2 instanceof lp7) {
                    cjb cjbVar = (cjb) zaVar2.p3;
                    cjbVar.b.getClass();
                    ((lp7) view2).setPosition(cjbVar.c(RecyclerView.S(view2)));
                    view2.setPressed(false);
                    break;
                }
                break;
            case 3:
                sr7 sr7Var = (sr7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    sr7Var.y0();
                    break;
                }
                break;
            case 4:
                ((View) obj2).invalidate();
                break;
            case 5:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    o08.s(2131749541, tL_starGiftUnique);
                    break;
                }
                break;
            case 6:
                ((l61) obj2).setLoading(((Boolean) obj).booleanValue());
                break;
            case 7:
                kjb kjbVar = (kjb) ((y48) obj2);
                gkb gkbVar = kjbVar.e2;
                gkbVar.Y0.p((pa7) obj);
                pgb pgbVar = gkbVar.L1;
                if (pgbVar != null && gkbVar.P1 != 1) {
                    boolean isEmpty = TextUtils.isEmpty(pgbVar.y);
                    boolean z = !isEmpty;
                    ((nn8) gkbVar.k1.c).a(!gkbVar.Y0.j(), false);
                    gkbVar.k1.setVisibility(0);
                    gkbVar.k1.animate().alpha(isEmpty ? 0.0f : 1.0f).withEndAction(new lb8((byte) 18, (Object) kjbVar, z)).start();
                }
                if (gkbVar.B0.i()) {
                    ArrayList arrayList2 = gkbVar.B0.h;
                    int size = arrayList2.size();
                    while (true) {
                        if (r7 < size) {
                            Object obj3 = arrayList2.get(r7);
                            r7++;
                            pgb pgbVar2 = ((jn2) obj3).n;
                            if (pgbVar2 != null && pgbVar2.K) {
                                break;
                            }
                        }
                    }
                }
                i = -1;
                gkbVar.l0(i, true, true);
                break;
            case 8:
                b78 b78Var = (b78) obj2;
                Integer num = (Integer) obj;
                FrameLayout frameLayout = b78Var.h;
                if (b78Var.getContext() != null) {
                    r7 = b78Var.getContext().getResources().getConfiguration().orientation == 2 ? 1 : 0;
                    int intValue = num.intValue() - bm.n;
                    if (bna.q == 1) {
                        ViewPropertyAnimator animate = frameLayout.animate();
                        if (intValue <= bm.M(20.0f)) {
                            height = 0.0f;
                        } else {
                            height = (((b78Var.getHeight() - intValue) / 2.0f) - (frameLayout.getHeight() / (r7 != 0 ? 1.0f : 2.0f))) - frameLayout.getTop();
                        }
                        ViewPropertyAnimator duration = animate.translationY(height).setDuration(320L);
                        t63 t63Var = t63.h;
                        duration.setInterpolator(t63Var).start();
                        b78Var.N.animate().alpha(intValue > bm.M(20.0f) ? 0.0f : 1.0f).setDuration(320L).setInterpolator(t63Var);
                        break;
                    }
                }
                break;
            case 9:
                ub8 ub8Var = (ub8) obj2;
                View view3 = (View) obj;
                bc8 bc8Var = ub8Var.q0;
                if (!(view3 instanceof xb8)) {
                    if (!(view3 instanceof gtb)) {
                        if (!(view3 instanceof tb8)) {
                            if (!(view3 instanceof zk5)) {
                                if (!(view3 instanceof hb8)) {
                                    if (!(view3 instanceof ac8)) {
                                        if (view3 instanceof sb8) {
                                            ((sb8) view3).updateColors();
                                            break;
                                        }
                                    } else {
                                        ub8Var.l((ac8) view3);
                                        break;
                                    }
                                } else {
                                    ((hb8) view3).d.invalidate();
                                    break;
                                }
                            } else {
                                view3.setBackgroundColor(bc8Var.getThemedColor(nwb.d6));
                                break;
                            }
                        } else {
                            view3.setBackgroundColor(bc8Var.getThemedColor(nwb.d6));
                            ((tb8) view3).updateColors();
                            break;
                        }
                    } else {
                        view3.setBackgroundColor(bc8Var.getThemedColor(nwb.d6));
                        ((gtb) view3).updateColors();
                        break;
                    }
                } else {
                    view3.setBackgroundColor(bc8Var.getThemedColor(nwb.d6));
                    ((xb8) view3).updateColors();
                    break;
                }
                break;
            case 10:
                ((pb8) obj2).b((Canvas) obj);
                break;
            case 11:
                ((sb8) obj2).c.d();
                break;
            case 12:
                zkb zkbVar = (zkb) obj2;
                zkbVar.k1 = false;
                zkbVar.U();
                break;
            case 13:
                lf8 lf8Var = (lf8) obj2;
                lf8Var.A1.b(lf8Var.D1, true, 0, ((Long) obj).longValue());
                lf8Var.dismiss();
                break;
            case 14:
                yo8 yo8Var = (yo8) obj2;
                ap8 ap8Var = (ap8) obj;
                yo8Var.h = ap8Var;
                yo8Var.c.a(ap8Var, true);
                bm.g3(new mk8(yo8Var, (byte) 12), 200L);
                break;
            case 15:
                ((ts1) obj2).E(((Integer) obj).intValue());
                break;
            case 16:
                jr8 jr8Var = (jr8) obj2;
                jr8Var.r = ((Integer) obj).intValue();
                View I1 = jr8Var.d.I1(4);
                if (I1 instanceof wtb) {
                    wtb wtbVar = (wtb) I1;
                    if (wtbVar.getFixedSize() <= 0 && jr8Var.r > 0) {
                        wtbVar.setText(jr8Var.a0());
                        jr8Var.Z(true);
                        break;
                    }
                }
                jr8Var.d.h3.O(true);
                jr8Var.Z(true);
                break;
            case 17:
                ogb ogbVar = (ogb) obj;
                cnc cncVar = ((pu8) obj2).n;
                if (cncVar != null) {
                    cncVar.setHDRInfo(ogbVar);
                    break;
                }
                break;
            case 18:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                ArrayList arrayList3 = privacySettingsActivity.Q;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj);
                privacySettingsActivity.F0(true);
                break;
            case 19:
                ic6[] ic6VarArr = (ic6[]) obj2;
                Boolean bool = (Boolean) obj;
                RectF rectF = ProfileActivity.s7;
                ViewPropertyAnimator scaleY = ic6VarArr[0].animate().alpha(bool.booleanValue() ? 0.0f : 1.0f).scaleX(bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 0.8f : 1.0f);
                t63 t63Var2 = t63.h;
                js8.t(scaleY, t63Var2, 600L);
                ic6VarArr[1].animate().alpha(bool.booleanValue() ? 1.0f : 0.0f).scaleX(!bool.booleanValue() ? 0.8f : 1.0f).scaleY(bool.booleanValue() ? 1.0f : 0.8f).setInterpolator(t63Var2).setDuration(600L).start();
                break;
            case 20:
                m79 m79Var = (m79) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (m79Var.E == null) {
                    if (tL_messages_stickerSet == null || tL_messages_stickerSet.documents == null) {
                        m79Var.G = true;
                    } else {
                        m79Var.E = tL_messages_stickerSet;
                    }
                    m79Var.e();
                    break;
                }
                break;
            case 21:
                e89 e89Var = (e89) obj2;
                TLRPC.TL_exportedContactToken tL_exportedContactToken = (TLRPC.TL_exportedContactToken) obj;
                o89 o89Var = e89Var.b;
                if (!e89Var.F && tL_exportedContactToken != null) {
                    e89Var.r = tL_exportedContactToken;
                    e89Var.s = 0L;
                    String str = tL_exportedContactToken.url;
                    String str2 = e89Var.c.b;
                    if (!TextUtils.equals(o89Var.f, str2) || o89Var.h) {
                        o89Var.f = str2;
                        o89Var.h = false;
                        o89Var.I5 = null;
                        o89Var.J5 = 0;
                    }
                    if (!TextUtils.equals(o89Var.d, str)) {
                        o89Var.d = str;
                        Utilities.e.b(new ip3(str, new g89(o89Var, str, (byte) 0)));
                    }
                    o89Var.setLinkExpires(tL_exportedContactToken.expires);
                    break;
                }
                break;
            case 22:
                o89 o89Var2 = (o89) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet2 != null && (arrayList = tL_messages_stickerSet2.documents) != null && !arrayList.isEmpty()) {
                    o89Var2.q8 = tL_messages_stickerSet2.documents.get(0);
                }
                o89Var2.invalidate();
                break;
            case 23:
                e99 e99Var = (e99) obj2;
                e99Var.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 5);
                bundle.putLong("user_id", e99Var.getUserConfig().e());
                bundle.putString("quick_reply", (String) obj);
                kw1 kw1Var = new kw1(bundle);
                kw1Var.ba = true;
                e99Var.presentFragment(kw1Var);
                break;
            case 24:
                bm.w1((w52) obj2);
                bm.g3((Runnable) obj, 80L);
                break;
            case 25:
                p99 p99Var = (p99) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Matrix matrix = p99Var.L;
                if (!p99Var.U) {
                    p99Var.J = bitmap;
                    Bitmap bitmap2 = p99Var.J;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    p99Var.K = new BitmapShader(bitmap2, tileMode, tileMode);
                    Paint paint = new Paint(2);
                    p99Var.M = paint;
                    paint.setShader(p99Var.K);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    bm.i(colorMatrix, nwb.I.o() ? 0.08f : 1.25f);
                    bm.h(colorMatrix, nwb.I.o() ? 0.02f : -0.15f);
                    p99Var.M.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    matrix.reset();
                    matrix.setScale(15.0f, 15.0f);
                    p99Var.K.setLocalMatrix(matrix);
                    break;
                } else {
                    p99Var.J.recycle();
                    break;
                }
            case 26:
                od9 od9Var = (od9) obj2;
                od9Var.R1.setLoading(false);
                go0.j(od9Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 27:
                ((Boolean) obj).getClass();
                fl9 fl9Var = ((hl9) obj2).d;
                if (fl9Var != null) {
                    fl9Var.run();
                    break;
                }
                break;
            case 28:
                ((so9) obj2).Q.X1((TL_iv.RichMessage) obj);
                break;
            default:
                jq9 jq9Var = (jq9) obj2;
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str3;
                    jq9Var.U1(pageblockmath);
                    break;
                }
                break;
        }
    }
}
