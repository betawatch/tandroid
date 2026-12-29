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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao0 implements ubf {
    public final /* synthetic */ byte a;

    public /* synthetic */ ao0(kj1 kj1Var) {
        this.a = (byte) 3;
    }

    @Override // ubf
    public final void a(Object obj) {
        dc7 messageObject;
        dc7 messageObject2;
        e T;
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
                kj1.n1((View) obj);
                break;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof pd2) && (messageObject = ((pd2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    messageObject.H = true;
                    break;
                }
                break;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof pd2) && (messageObject2 = ((pd2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    break;
                }
                break;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof eb9) {
                    ((eb9) view4).c.invalidate();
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
                ((zj3) ((View) obj)).invalidate();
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
                ((gd5) obj).a();
                break;
            case 14:
                ((gd5) obj).b();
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
                    mob.w(null, 2131748393, v41.b0(T), null);
                }
                boolean booleanValue = bool.booleanValue();
                ArrayList arrayList = LocalTranslate.i;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    hi6 hi6Var = (hi6) arrayList.get(size);
                    if (qi6.b(hi6Var.a)) {
                        arrayList.remove(size);
                        hi6Var.b.run();
                    } else if (!booleanValue && !qi6.d(hi6Var.a)) {
                        arrayList.remove(size);
                        hi6Var.c.run();
                    }
                }
                if (arrayList.isEmpty()) {
                    LocalTranslate.h.clear();
                    qi6.m.remove(LocalTranslate.k);
                    xd1 xd1Var = LocalTranslate.j;
                    if (xd1Var != null) {
                        xd1Var.b();
                        LocalTranslate.j = null;
                        break;
                    }
                }
                break;
            case 18:
                View view7 = (View) obj;
                if (view7 instanceof s87) {
                    s87 s87Var = (s87) view7;
                    s87Var.b.invalidate();
                    s87Var.c.invalidate();
                    break;
                } else if (view7 instanceof eb9) {
                    ((eb9) view7).c.invalidate();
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
                    nm.h3(new ln6((byte) 9));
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
                if (view8 instanceof eb9) {
                    ((eb9) view8).d.a(false, true);
                    break;
                }
                break;
            case 24:
                HashSet hashSet = (HashSet) obj;
                String str = fj6.D0().B.f;
                hashSet.addAll(zn9.k0());
                SharedPreferences.Editor edit = mk7.g1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                zn9.s = false;
                for (int i2 = 0; i2 < 4; i2++) {
                    try {
                        mk7.w1(i2).o4.i();
                    } catch (Exception unused) {
                    }
                }
                break;
            case 25:
                ex7.e().k(((Boolean) obj).booleanValue() ? 101 : ex7.m1, 4);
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
                if (view10 instanceof qcb) {
                    ((qcb) view10).a(true);
                    break;
                }
                break;
            default:
                View view11 = (View) obj;
                if (view11 instanceof qcb) {
                    ((qcb) view11).c(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ao0(byte b) {
        this.a = b;
    }
}
