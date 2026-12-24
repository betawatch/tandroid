// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gba implements jo9, lo9, aq3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ gba(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // aq3
    public final boolean J() {
        return false;
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.j0().a = !r9.a;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.j0().b = !r9.b;
            saveToGallerySettingsActivity.k0();
            saveToGallerySettingsActivity.l0();
            return;
        }
        if (((iba) arrayList.get(i)).a != 1) {
            if (((iba) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((iba) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((iba) arrayList.get(i)).a == 4) {
                ef efVar = el.L(saveToGallerySettingsActivity.getParentActivity(), xo6.M0(2131747475, null), xo6.M0(2131747476, null), xo6.M0(2131751521, null), new hy9(saveToGallerySettingsActivity, (byte) 16), null).a;
                efVar.show();
                efVar.i();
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
        gq3 gq3Var = new gq3(bundle2);
        gq3Var.H2 = new gba(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(gq3Var);
    }

    @Override // aq3
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((dt7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // aq3
    public final boolean v(gq3 gq3Var) {
        return false;
    }

    @Override // lo9
    public final void e() {
    }

    @Override // lo9
    public final void j(float f) {
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }

    @Override // lo9
    public final boolean f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((iba) arrayList.get(i)).a != 2) {
            return false;
        }
        kba kbaVar = ((iba) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, xo6.M0(2131751203, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, xo6.M0(2131751465, null), false, null);
        int i2 = l8c.j7;
        c2.d(l8c.v0(null, i2, false), l8c.v0(null, i2, false));
        o8 N = el.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new wf((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new r75(saveToGallerySettingsActivity, N, kbaVar, (byte) 19));
        return true;
    }
}
