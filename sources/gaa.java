// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gaa implements jn9, ln9, yp3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ gaa(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // jn9
    public final boolean G(View view) {
        return false;
    }

    @Override // yp3
    public final boolean J() {
        return false;
    }

    @Override // jn9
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
        if (((iaa) arrayList.get(i)).a != 1) {
            if (((iaa) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((iaa) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((iaa) arrayList.get(i)).a == 4) {
                ef efVar = el.L(saveToGallerySettingsActivity.getParentActivity(), uo6.M0(2131747478, null), uo6.M0(2131747479, null), uo6.M0(2131751521, null), new ov9(saveToGallerySettingsActivity, (byte) 18), null).a;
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
        eq3 eq3Var = new eq3(bundle2);
        eq3Var.H2 = new gaa(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(eq3Var);
    }

    @Override // yp3
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((ps7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // yp3
    public final boolean v(eq3 eq3Var) {
        return false;
    }

    @Override // ln9
    public final void e() {
    }

    @Override // ln9
    public final void j(float f) {
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
    }

    @Override // ln9
    public final boolean f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((iaa) arrayList.get(i)).a != 2) {
            return false;
        }
        kaa kaaVar = ((iaa) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, uo6.M0(2131751203, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, uo6.M0(2131751465, null), false, null);
        int i2 = d7c.j7;
        c2.d(d7c.v0(null, i2, false), d7c.v0(null, i2, false));
        o8 N = el.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new wf((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new o75(saveToGallerySettingsActivity, N, kaaVar, (byte) 19));
        return true;
    }
}
