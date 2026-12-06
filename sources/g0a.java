// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class g0a implements rd9, td9, rl3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ g0a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // rl3
    public final boolean F() {
        return false;
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.c0().a = !r9.a;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.c0().b = !r9.b;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
            return;
        }
        if (((i0a) arrayList.get(i)).a != 1) {
            if (((i0a) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((i0a) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((i0a) arrayList.get(i)).a == 4) {
                wd wdVar = xj.L(saveToGallerySettingsActivity.getParentActivity(), fg6.M0(2131747588, null), fg6.M0(2131747589, null), fg6.M0(2131751556, null), new lx9(saveToGallerySettingsActivity, (byte) 2), null).a;
                wdVar.show();
                wdVar.k();
                return;
            }
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("onlySelect", true);
        bundle2.putBoolean("checkCanWrite", false);
        int i2 = saveToGallerySettingsActivity.a;
        if (i2 == 2) {
            bundle2.putInt("dialogsType", 6);
        } else if (i2 == 4) {
            bundle2.putInt("dialogsType", 5);
        } else {
            bundle2.putInt("dialogsType", 4);
        }
        bundle2.putBoolean("allowGlobalSearch", false);
        xl3 xl3Var = new xl3(bundle2);
        xl3Var.E2 = new g0a(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(xl3Var);
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // rl3
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((fk7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // rl3
    public final boolean u(xl3 xl3Var) {
        return false;
    }

    @Override // td9
    public final void j() {
    }

    @Override // td9
    public final void o(float f) {
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }

    @Override // td9
    public final boolean c(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((i0a) arrayList.get(i)).a != 2) {
            return false;
        }
        k0a k0aVar = ((i0a) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, fg6.M0(2131751238, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, fg6.M0(2131751500, null), false, null);
        int i2 = svb.p7;
        c2.d(svb.x0(null, i2, false), svb.x0(null, i2, false));
        o8 N = xj.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new oe((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new j05(saveToGallerySettingsActivity, N, k0aVar, (byte) 19));
        return true;
    }
}
