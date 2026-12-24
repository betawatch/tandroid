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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn0 implements cqc {
    public final /* synthetic */ byte a;

    public /* synthetic */ hn0(fj1 fj1Var) {
        this.a = (byte) 3;
    }

    @Override // cqc
    public final void a(Object obj) {
        fc7 messageObject;
        fc7 messageObject2;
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
                fj1.g1((View) obj);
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
                if (view4 instanceof wb9) {
                    ((wb9) view4).c.invalidate();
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
                ((jj3) ((View) obj)).invalidate();
                break;
            case 10:
                break;
            case 11:
                View view6 = (View) obj;
                if (view6 instanceof ly0) {
                    ((ly0) view6).getTextView().invalidate();
                    break;
                } else {
                    view6.invalidate();
                    break;
                }
            case 12:
                ((View) obj).invalidate();
                break;
            case 13:
                ((bc5) obj).a();
                break;
            case 14:
                ((bc5) obj).b();
                break;
            case 15:
                ((Boolean) obj).getClass();
                break;
            case 16:
                break;
            case 17:
                View view7 = (View) obj;
                if (view7 instanceof q87) {
                    q87 q87Var = (q87) view7;
                    q87Var.b.invalidate();
                    q87Var.c.invalidate();
                    break;
                } else if (view7 instanceof wb9) {
                    ((wb9) view7).c.invalidate();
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
                        T.presentFragment(ProfileActivity.d3(l.longValue()));
                        break;
                    }
                } else {
                    bm.g3(new ft6((byte) 6));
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
                RectF rectF = ProfileActivity.g7;
                break;
            case 22:
                View view8 = (View) obj;
                if (view8 instanceof wb9) {
                    ((wb9) view8).d.a(false, true);
                    break;
                }
                break;
            case 23:
                HashSet hashSet = (HashSet) obj;
                String str = wi6.D0().B.f;
                hashSet.addAll(yo9.c0());
                SharedPreferences.Editor edit = pk7.e1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                yo9.s = false;
                for (int i = 0; i < 4; i++) {
                    try {
                        pk7.u1(i).l4.g();
                    } catch (Exception unused) {
                    }
                }
                break;
            case 24:
                xw7.e().k(((Boolean) obj).booleanValue() ? 101 : xw7.m1, 4);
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
                if (view10 instanceof reb) {
                    ((reb) view10).a(true);
                    break;
                }
                break;
            default:
                View view11 = (View) obj;
                if (view11 instanceof reb) {
                    ((reb) view11).c(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hn0(byte b) {
        this.a = b;
    }
}
