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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class un0 implements yjf {
    public final /* synthetic */ byte a;

    public /* synthetic */ un0(ti1 ti1Var) {
        this.a = (byte) 3;
    }

    @Override // yjf
    public final void a(Object obj) {
        z77 messageObject;
        z77 messageObject2;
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
                ti1.n1((View) obj);
                break;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof hc2) && (messageObject = ((hc2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    messageObject.H = true;
                    break;
                }
                break;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof hc2) && (messageObject2 = ((hc2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    break;
                }
                break;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof x59) {
                    ((x59) view4).c.invalidate();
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
                ((ii3) ((View) obj)).invalidate();
                break;
            case 10:
                break;
            case 11:
                View view6 = (View) obj;
                if (view6 instanceof my0) {
                    ((my0) view6).getTextView().invalidate();
                    break;
                } else {
                    view6.invalidate();
                    break;
                }
            case 12:
                ((View) obj).invalidate();
                break;
            case 13:
                ((ma5) obj).a();
                break;
            case 14:
                ((ma5) obj).b();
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
                    loa.v(null, 2131748393, j41.b0(T), null);
                }
                boolean booleanValue = bool.booleanValue();
                ArrayList arrayList = LocalTranslate.i;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    te6 te6Var = (te6) arrayList.get(size);
                    if (cf6.b(te6Var.a)) {
                        arrayList.remove(size);
                        te6Var.b.run();
                    } else if (!booleanValue && !cf6.d(te6Var.a)) {
                        arrayList.remove(size);
                        te6Var.c.run();
                    }
                }
                if (arrayList.isEmpty()) {
                    LocalTranslate.h.clear();
                    cf6.m.remove(LocalTranslate.k);
                    id1 id1Var = LocalTranslate.j;
                    if (id1Var != null) {
                        id1Var.b();
                        LocalTranslate.j = null;
                        break;
                    }
                }
                break;
            case 18:
                View view7 = (View) obj;
                if (view7 instanceof t47) {
                    t47 t47Var = (t47) view7;
                    t47Var.b.invalidate();
                    t47Var.c.invalidate();
                    break;
                } else if (view7 instanceof x59) {
                    ((x59) view7).c.invalidate();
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
                    pm.h3(new uj6((byte) 9));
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
                if (view8 instanceof x59) {
                    ((x59) view8).d.a(false, true);
                    break;
                }
                break;
            case 24:
                HashSet hashSet = (HashSet) obj;
                String str = rf6.D0().B.f;
                hashSet.addAll(mi9.j0());
                SharedPreferences.Editor edit = gg7.g1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                mi9.s = false;
                for (int i2 = 0; i2 < 4; i2++) {
                    try {
                        gg7.w1(i2).o4.i();
                    } catch (Exception unused) {
                    }
                }
                break;
            case 25:
                ws7.e().k(((Boolean) obj).booleanValue() ? 101 : ws7.m1, 4);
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
                if (view10 instanceof p5b) {
                    ((p5b) view10).a(true);
                    break;
                }
                break;
            default:
                View view11 = (View) obj;
                if (view11 instanceof p5b) {
                    ((p5b) view11).c(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ un0(byte b) {
        this.a = b;
    }
}
