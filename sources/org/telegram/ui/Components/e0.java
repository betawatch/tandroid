package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e0 extends bh9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public n19 h;
    public String n;
    public final /* synthetic */ ThemeEditorView.EditorAlert r;

    public e0(ThemeEditorView.EditorAlert editorAlert, Context context) {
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

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override // gh9
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override // gh9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        if (ci9Var.f == 0) {
            int i2 = i - 1;
            cne cneVar = (cne) ((ArrayList) this.e.get(i2)).get(0);
            int c = cneVar.e == yle.ye ? 0 : cneVar.c();
            wie wieVar = (wie) ci9Var.a;
            wieVar.a.setText((CharSequence) this.f.get(i2));
            wieVar.b = c;
            wieVar.setWillNotDraw(c == 0);
            wieVar.invalidate();
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View wieVar;
        Context context = this.c;
        if (i != 0) {
            wieVar = new View(context);
            wieVar.setLayoutParams(new oh9(-1, nm.M(56.0f)));
        } else {
            wieVar = new wie(context);
            wieVar.setLayoutParams(new oh9(-1, -2));
        }
        return new mg9(wieVar);
    }
}
