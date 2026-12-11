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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn0 implements xkc {
    public final /* synthetic */ byte a;

    public /* synthetic */ jn0(fj1 fj1Var) {
        this.a = (byte) 3;
    }

    @Override // xkc
    public final void a(Object obj) {
        ca7 messageObject;
        ca7 messageObject2;
        switch (this.a) {
            case 0:
                View view = (View) obj;
                if (view instanceof eb) {
                    ((eb) view).setChecked(false);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                fj1.g1((View) obj);
                break;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof td2) && (messageObject = ((td2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    messageObject.H = true;
                    break;
                }
                break;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof td2) && (messageObject2 = ((td2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    break;
                }
                break;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof u89) {
                    ((u89) view4).c.invalidate();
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
                ((xi3) ((View) obj)).invalidate();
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
                ((xa5) obj).a();
                break;
            case 14:
                ((xa5) obj).b();
                break;
            case 15:
                ((Boolean) obj).getClass();
                break;
            case 16:
                break;
            case 17:
                View view7 = (View) obj;
                if (view7 instanceof m67) {
                    m67 m67Var = (m67) view7;
                    m67Var.b.invalidate();
                    m67Var.c.invalidate();
                    break;
                } else if (view7 instanceof u89) {
                    ((u89) view7).c.invalidate();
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
                    am.f3(new km6((byte) 8));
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
                if (view8 instanceof u89) {
                    ((u89) view8).d.a(false, true);
                    break;
                }
                break;
            case 23:
                HashSet hashSet = (HashSet) obj;
                String str = jh6.D0().B.f;
                hashSet.addAll(sl9.d0());
                SharedPreferences.Editor edit = li7.e1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                sl9.s = false;
                for (int i = 0; i < 4; i++) {
                    try {
                        li7.s1(i).l4.g();
                    } catch (Exception unused) {
                    }
                }
                break;
            case 24:
                ru7.e().k(((Boolean) obj).booleanValue() ? 101 : ru7.m1, 4);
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
                if (view10 instanceof ebb) {
                    ((ebb) view10).a(true);
                    break;
                }
                break;
            default:
                View view11 = (View) obj;
                if (view11 instanceof ebb) {
                    ((ebb) view11).c(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jn0(byte b) {
        this.a = b;
    }
}
