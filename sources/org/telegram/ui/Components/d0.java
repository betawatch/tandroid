package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d0 extends sd9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public a69 h;
    public String n;
    public final /* synthetic */ ThemeEditorView.EditorAlert r;

    public d0(ThemeEditorView.EditorAlert editorAlert, Context context) {
        this.r = editorAlert;
        this.c = context;
    }

    public static CharSequence E(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String trim = str.trim();
        String lowerCase = trim.toLowerCase();
        int i = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(str2, i);
            if (indexOf == -1) {
                break;
            }
            int length = str2.length() + indexOf;
            if (i != 0) {
                if (i != indexOf + 1) {
                    spannableStringBuilder.append((CharSequence) trim.substring(i, indexOf));
                }
            } else if (indexOf != 0) {
                spannableStringBuilder.append((CharSequence) trim.substring(0, indexOf));
            }
            String substring = trim.substring(indexOf, Math.min(trim.length(), length));
            if (substring.startsWith(" ")) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            String trim2 = substring.trim();
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) trim2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-11697229), length2, trim2.length() + length2, 33);
            i = length;
        }
        if (i != -1 && i < trim.length()) {
            spannableStringBuilder.append((CharSequence) trim.substring(i));
        }
        return spannableStringBuilder;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // yd9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        if (ue9Var.f == 0) {
            int i2 = i - 1;
            lwb lwbVar = (lwb) ((ArrayList) this.e.get(i2)).get(0);
            int c = lwbVar.e == lvb.Ee ? 0 : lwbVar.c();
            ksb ksbVar = (ksb) ue9Var.a;
            ksbVar.a.setText((CharSequence) this.f.get(i2));
            ksbVar.b = c;
            ksbVar.setWillNotDraw(c == 0);
            ksbVar.invalidate();
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View ksbVar;
        Context context = this.c;
        if (i != 0) {
            ksbVar = new View(context);
            ksbVar.setLayoutParams(new ge9(-1, pl.M(56.0f)));
        } else {
            ksbVar = new ksb(context);
            ksbVar.setLayoutParams(new ge9(-1, -2));
        }
        return new dd9(ksbVar);
    }
}
