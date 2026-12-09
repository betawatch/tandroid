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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn0 implements glc {
    public final /* synthetic */ byte a;

    public /* synthetic */ jn0(hj1 hj1Var) {
        this.a = (byte) 3;
    }

    @Override // glc
    public final void a(Object obj) {
        pa7 messageObject;
        pa7 messageObject2;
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
                hj1.f1((View) obj);
                break;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof vd2) && (messageObject = ((vd2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    messageObject.H = true;
                    break;
                }
                break;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof vd2) && (messageObject2 = ((vd2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    break;
                }
                break;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof d99) {
                    ((d99) view4).c.invalidate();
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
                ((yi3) ((View) obj)).invalidate();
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
                ((ya5) obj).a();
                break;
            case 14:
                ((ya5) obj).b();
                break;
            case 15:
                ((Boolean) obj).getClass();
                break;
            case 16:
                View view7 = (View) obj;
                if (view7 instanceof fb) {
                    ((fb) view7).setChecked(false);
                    break;
                }
                break;
            case 17:
                break;
            case 18:
                View view8 = (View) obj;
                if (view8 instanceof y67) {
                    y67 y67Var = (y67) view8;
                    y67Var.b.invalidate();
                    y67Var.c.invalidate();
                    break;
                } else if (view8 instanceof d99) {
                    ((d99) view8).c.invalidate();
                    break;
                } else {
                    view8.invalidate();
                    break;
                }
            case 19:
                Long l = (Long) obj;
                if (l != null && l.longValue() != Long.MAX_VALUE) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(ProfileActivity.a3(l.longValue()));
                        break;
                    }
                } else {
                    bm.f3(new lm6((byte) 8));
                    break;
                }
                break;
            case 20:
                Drawable[] drawableArr = PhotoViewer.f9;
                break;
            case 21:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 22:
                RectF rectF = ProfileActivity.s7;
                break;
            case 23:
                View view9 = (View) obj;
                if (view9 instanceof d99) {
                    ((d99) view9).d.a(false, true);
                    break;
                }
                break;
            case 24:
                HashSet hashSet = (HashSet) obj;
                String str = kh6.D0().B.f;
                hashSet.addAll(am9.c0());
                SharedPreferences.Editor edit = xi7.e1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                am9.s = false;
                for (int i = 0; i < 4; i++) {
                    try {
                        xi7.s1(i).l4.g();
                    } catch (Exception unused) {
                    }
                }
                break;
            case 25:
                dv7.e().k(((Boolean) obj).booleanValue() ? 101 : dv7.m1, 4);
                break;
            case 26:
                View view10 = (View) obj;
                view10.setScaleX(1.0f);
                view10.setScaleY(1.0f);
                break;
            case 27:
                break;
            case 28:
                View view11 = (View) obj;
                if (view11 instanceof ibb) {
                    ((ibb) view11).a(true);
                    break;
                }
                break;
            default:
                View view12 = (View) obj;
                if (view12 instanceof ibb) {
                    ((ibb) view12).c(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jn0(byte b) {
        this.a = b;
    }
}
