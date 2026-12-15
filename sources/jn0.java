// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn0 implements xmc {
    public final /* synthetic */ byte a;

    public /* synthetic */ jn0(ij1 ij1Var) {
        this.a = (byte) 3;
    }

    @Override // xmc
    public final void a(Object obj) {
        ab7 messageObject;
        ab7 messageObject2;
        switch (this.a) {
            case 0:
                View view = (View) obj;
                if (view instanceof fb) {
                    ((fb) view).setChecked(false);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                ij1.g1((View) obj);
                break;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof yd2) && (messageObject = ((yd2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    messageObject.H = true;
                    break;
                }
                break;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof yd2) && (messageObject2 = ((yd2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    break;
                }
                break;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof y99) {
                    ((y99) view4).c.invalidate();
                    break;
                }
                break;
            case 7:
                View view5 = (View) obj;
                view5.setAlpha(1.0f);
                view5.setTranslationX(0.0f);
                view5.setTranslationY(0.0f);
                break;
            case 8:
                ((View) obj).setTranslationY(0.0f);
                break;
            case 9:
                ((kj3) ((View) obj)).invalidate();
                break;
            case 10:
                break;
            case 11:
                View view6 = (View) obj;
                if (view6 instanceof py0) {
                    ((py0) view6).getTextView().invalidate();
                    break;
                } else {
                    view6.invalidate();
                    break;
                }
            case 12:
                ((View) obj).invalidate();
                break;
            case 13:
                ((rb5) obj).a();
                break;
            case 14:
                ((rb5) obj).b();
                break;
            case 15:
                ((Boolean) obj).getClass();
                break;
            case 16:
                break;
            case 17:
                View view7 = (View) obj;
                if (view7 instanceof k77) {
                    k77 k77Var = (k77) view7;
                    k77Var.b.invalidate();
                    k77Var.c.invalidate();
                    break;
                } else if (view7 instanceof y99) {
                    ((y99) view7).c.invalidate();
                    break;
                } else {
                    view7.invalidate();
                    break;
                }
            case 18:
                Long l = (Long) obj;
                if (l != null && l.longValue() != Long.MAX_VALUE) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(ProfileActivity.b3(l.longValue()));
                        break;
                    }
                } else {
                    bm.f3(new kn6((byte) 7));
                    break;
                }
                break;
            case 19:
                Drawable[] drawableArr = PhotoViewer.f9;
                break;
            case 20:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 21:
                RectF rectF = ProfileActivity.s7;
                break;
            case 22:
                View view8 = (View) obj;
                if (view8 instanceof y99) {
                    ((y99) view8).d.a(false, true);
                    break;
                }
                break;
            case 23:
                HashSet hashSet = (HashSet) obj;
                String str = hi6.D0().B.f;
                hashSet.addAll(ym9.d0());
                SharedPreferences.Editor edit = lj7.e1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                ym9.s = false;
                for (int i = 0; i < 4; i++) {
                    try {
                        lj7.s1(i).l4.g();
                    } catch (Exception unused) {
                    }
                }
                break;
            case 24:
                rv7.e().k(((Boolean) obj).booleanValue() ? 101 : rv7.m1, 4);
                break;
            case 25:
                View view9 = (View) obj;
                view9.setScaleX(1.0f);
                view9.setScaleY(1.0f);
                break;
            case 26:
                break;
            case 27:
                View view10 = (View) obj;
                if (view10 instanceof ucb) {
                    ((ucb) view10).a(true);
                    break;
                }
                break;
            default:
                View view11 = (View) obj;
                if (view11 instanceof ucb) {
                    ((ucb) view11).c(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jn0(byte b) {
        this.a = b;
    }
}
