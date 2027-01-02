// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn0 implements xjf {
    public final /* synthetic */ byte a;

    public /* synthetic */ rn0(mi1 mi1Var) {
        this.a = (byte) 3;
    }

    @Override // xjf
    public final void a(Object obj) {
        n57 messageObject;
        n57 messageObject2;
        e T;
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
                mi1.n1((View) obj);
                break;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof nb2) && (messageObject = ((nb2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    messageObject.H = true;
                    break;
                }
                break;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof nb2) && (messageObject2 = ((nb2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    break;
                }
                break;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof k29) {
                    ((k29) view4).c.invalidate();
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
                ((fh3) ((View) obj)).invalidate();
                break;
            case 10:
                break;
            case 11:
                View view6 = (View) obj;
                if (view6 instanceof hy0) {
                    ((hy0) view6).getTextView().invalidate();
                    break;
                } else {
                    view6.invalidate();
                    break;
                }
            case 12:
                ((View) obj).invalidate();
                break;
            case 13:
                ((q85) obj).a();
                break;
            case 14:
                ((q85) obj).b();
                break;
            case 15:
                ((Boolean) obj).getClass();
                break;
            case 16:
                break;
            case 17:
                Boolean bool = (Boolean) obj;
                int i = LocalTranslate.a;
                if (!bool.booleanValue() && (T = LaunchActivity.T()) != null) {
                    dja.u(null, 2131748393, d41.b0(T), null);
                }
                boolean booleanValue = bool.booleanValue();
                ArrayList arrayList = LocalTranslate.i;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    qc6 qc6Var = (qc6) arrayList.get(size);
                    if (xc6.b(qc6Var.a)) {
                        arrayList.remove(size);
                        qc6Var.b.run();
                    } else if (!booleanValue && !xc6.d(qc6Var.a)) {
                        arrayList.remove(size);
                        qc6Var.c.run();
                    }
                }
                if (arrayList.isEmpty()) {
                    LocalTranslate.h.clear();
                    xc6.m.remove(LocalTranslate.k);
                    cd1 cd1Var = LocalTranslate.j;
                    if (cd1Var != null) {
                        cd1Var.b();
                        LocalTranslate.j = null;
                        break;
                    }
                }
                break;
            case 18:
                View view7 = (View) obj;
                if (view7 instanceof l27) {
                    l27 l27Var = (l27) view7;
                    l27Var.b.invalidate();
                    l27Var.c.invalidate();
                    break;
                } else if (view7 instanceof k29) {
                    ((k29) view7).c.invalidate();
                    break;
                } else {
                    view7.invalidate();
                    break;
                }
            case 19:
                Long l = (Long) obj;
                if (l != null && l.longValue() != Long.MAX_VALUE) {
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(ProfileActivity.m3(l.longValue()));
                        break;
                    }
                } else {
                    pm.h3(new ph6((byte) 9));
                    break;
                }
                break;
            case 20:
                Drawable[] drawableArr = PhotoViewer.m9;
                break;
            case 21:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 22:
                RectF rectF = ProfileActivity.o7;
                break;
            case 23:
                View view8 = (View) obj;
                if (view8 instanceof k29) {
                    ((k29) view8).d.a(false, true);
                    break;
                }
                break;
            case 24:
                HashSet hashSet = (HashSet) obj;
                String str = md6.D0().B.f;
                hashSet.addAll(re9.i0());
                SharedPreferences.Editor edit = rd7.g1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                re9.s = false;
                for (int i2 = 0; i2 < 4; i2++) {
                    try {
                        rd7.w1(i2).o4.i();
                    } catch (Exception unused) {
                    }
                }
                break;
            case 25:
                jq7.e().k(((Boolean) obj).booleanValue() ? 101 : jq7.m1, 4);
                break;
            case 26:
                View view9 = (View) obj;
                view9.setScaleX(1.0f);
                view9.setScaleY(1.0f);
                break;
            case 27:
                break;
            case 28:
                View view10 = (View) obj;
                if (view10 instanceof p0b) {
                    ((p0b) view10).a(true);
                    break;
                }
                break;
            default:
                View view11 = (View) obj;
                if (view11 instanceof p0b) {
                    ((p0b) view11).c(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rn0(byte b) {
        this.a = b;
    }
}
