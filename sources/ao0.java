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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao0 implements d8f {
    public final /* synthetic */ byte a;

    public /* synthetic */ ao0(jj1 jj1Var) {
        this.a = (byte) 3;
    }

    @Override // d8f
    public final void a(Object obj) {
        xa7 messageObject;
        xa7 messageObject2;
        switch (this.a) {
            case 0:
                View view = (View) obj;
                if (view instanceof db) {
                    ((db) view).setChecked(false);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                jj1.n1((View) obj);
                break;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof od2) && (messageObject = ((od2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    messageObject.H = true;
                    break;
                }
                break;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof od2) && (messageObject2 = ((od2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    break;
                }
                break;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof l99) {
                    ((l99) view4).c.invalidate();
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
                ((yj3) ((View) obj)).invalidate();
                break;
            case 10:
                break;
            case 11:
                View view6 = (View) obj;
                if (view6 instanceof xy0) {
                    ((xy0) view6).getTextView().invalidate();
                    break;
                } else {
                    view6.invalidate();
                    break;
                }
            case 12:
                ((View) obj).invalidate();
                break;
            case 13:
                ((ed5) obj).a();
                break;
            case 14:
                ((ed5) obj).b();
                break;
            case 15:
                ((Boolean) obj).getClass();
                break;
            case 16:
                break;
            case 17:
                View view7 = (View) obj;
                if (view7 instanceof m77) {
                    m77 m77Var = (m77) view7;
                    m77Var.b.invalidate();
                    m77Var.c.invalidate();
                    break;
                } else if (view7 instanceof l99) {
                    ((l99) view7).c.invalidate();
                    break;
                } else {
                    view7.invalidate();
                    break;
                }
            case 18:
                Long l = (Long) obj;
                if (l != null && l.longValue() != Long.MAX_VALUE) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(ProfileActivity.m3(l.longValue()));
                        break;
                    }
                } else {
                    nm.h3(new yt6((byte) 5));
                    break;
                }
                break;
            case 19:
                Drawable[] drawableArr = PhotoViewer.i9;
                break;
            case 20:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 21:
                RectF rectF = ProfileActivity.o7;
                break;
            case 22:
                View view8 = (View) obj;
                if (view8 instanceof l99) {
                    ((l99) view8).d.a(false, true);
                    break;
                }
                break;
            case 23:
                HashSet hashSet = (HashSet) obj;
                String str = ki6.D0().B.f;
                hashSet.addAll(gm9.k0());
                SharedPreferences.Editor edit = gj7.g1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                gm9.s = false;
                for (int i = 0; i < 4; i++) {
                    try {
                        gj7.w1(i).o4.g();
                    } catch (Exception unused) {
                    }
                }
                break;
            case 24:
                yv7.e().k(((Boolean) obj).booleanValue() ? 101 : yv7.m1, 4);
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
                if (view10 instanceof xab) {
                    ((xab) view10).a(true);
                    break;
                }
                break;
            default:
                View view11 = (View) obj;
                if (view11 instanceof xab) {
                    ((xab) view11).c(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ao0(byte b) {
        this.a = b;
    }
}
