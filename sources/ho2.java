// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ho2 implements TextWatcher {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public final /* synthetic */ Object d;

    public ho2(io2 io2Var, int i, int i2) {
        this.a = (byte) 0;
        this.d = io2Var;
        this.b = i;
        this.c = i2;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                int i9 = this.c;
                int i10 = this.b;
                io2 io2Var = (io2) obj;
                if (!io2Var.d && (length = editable.length()) >= 1) {
                    if (length > 1) {
                        String obj2 = editable.toString();
                        io2Var.d = true;
                        int i11 = i10;
                        for (int i12 = 0; i12 < Math.min(i9 - i10, length); i12++) {
                            if (i12 == 0) {
                                editable.replace(0, length, obj2.substring(i12, i12 + 1));
                            } else {
                                i11++;
                                int i13 = i10 + i12;
                                vo2[] vo2VarArr = io2Var.f;
                                if (i13 < vo2VarArr.length) {
                                    vo2VarArr[i13].setText(obj2.substring(i12, i12 + 1));
                                }
                            }
                        }
                        io2Var.d = false;
                        i10 = i11;
                    }
                    int i14 = i10 + 1;
                    if (i14 >= 0) {
                        vo2[] vo2VarArr2 = io2Var.f;
                        if (i14 < vo2VarArr2.length) {
                            vo2 vo2Var = vo2VarArr2[i14];
                            vo2Var.setSelection(vo2Var.length());
                            io2Var.f[i14].requestFocus();
                        }
                    }
                    if ((i10 == i9 - 1 || (i10 == i9 - 2 && length >= 2)) && io2Var.getCode().length() == i9) {
                        io2Var.a();
                        break;
                    }
                }
                break;
            case 1:
                uu6 uu6Var = (uu6) obj;
                su6 su6Var = uu6Var.b;
                if (!uu6Var.P) {
                    int selectionStart = su6Var.getSelectionStart();
                    String obj3 = su6Var.getText().toString();
                    if (this.b == 3) {
                        obj3 = obj3.substring(0, this.c).concat(obj3.substring(this.c + 1));
                        selectionStart--;
                    }
                    StringBuilder sb = new StringBuilder(obj3.length());
                    int i15 = 0;
                    while (i15 < obj3.length()) {
                        int i16 = i15 + 1;
                        String substring = obj3.substring(i15, i16);
                        if ("0123456789".contains(substring)) {
                            sb.append(substring);
                        }
                        i15 = i16;
                    }
                    uu6Var.P = true;
                    String hintText = su6Var.getHintText();
                    if (hintText != null) {
                        int i17 = 0;
                        while (true) {
                            if (i17 < sb.length()) {
                                if (i17 < hintText.length()) {
                                    if (hintText.charAt(i17) == ' ') {
                                        sb.insert(i17, ' ');
                                        i17++;
                                        if (selectionStart == i17 && (i2 = this.b) != 2 && i2 != 3) {
                                            selectionStart++;
                                        }
                                    }
                                    i17++;
                                } else {
                                    sb.insert(i17, ' ');
                                    if (selectionStart == i17 + 1 && (i = this.b) != 2 && i != 3) {
                                        selectionStart++;
                                    }
                                }
                            }
                        }
                    }
                    editable.replace(0, editable.length(), sb);
                    if (selectionStart >= 0) {
                        su6Var.setSelection(Math.min(selectionStart, su6Var.length()));
                    }
                    su6Var.invalidate();
                    uu6Var.q();
                    uu6Var.P = false;
                    break;
                }
                break;
            case 2:
                dz7 dz7Var = (dz7) obj;
                if (!dz7Var.x1) {
                    int selectionStart2 = dz7Var.I1.getSelectionStart();
                    String obj4 = dz7Var.I1.getText().toString();
                    if (this.b == 3) {
                        obj4 = obj4.substring(0, this.c).concat(obj4.substring(this.c + 1));
                        selectionStart2--;
                    }
                    StringBuilder sb2 = new StringBuilder(obj4.length());
                    int i18 = 0;
                    while (i18 < obj4.length()) {
                        int i19 = i18 + 1;
                        String substring2 = obj4.substring(i18, i19);
                        if ("0123456789".contains(substring2)) {
                            sb2.append(substring2);
                        }
                        i18 = i19;
                    }
                    dz7Var.x1 = true;
                    String hintText2 = dz7Var.I1.getHintText();
                    if (hintText2 != null) {
                        int i20 = 0;
                        while (true) {
                            if (i20 < sb2.length()) {
                                if (i20 < hintText2.length()) {
                                    if (hintText2.charAt(i20) == ' ') {
                                        sb2.insert(i20, ' ');
                                        i20++;
                                        if (selectionStart2 == i20 && (i4 = this.b) != 2 && i4 != 3) {
                                            selectionStart2++;
                                        }
                                    }
                                    i20++;
                                } else {
                                    sb2.insert(i20, ' ');
                                    if (selectionStart2 == i20 + 1 && (i3 = this.b) != 2 && i3 != 3) {
                                        selectionStart2++;
                                    }
                                }
                            }
                        }
                    }
                    editable.replace(0, editable.length(), sb2);
                    if (selectionStart2 >= 0) {
                        cz7 cz7Var = dz7Var.I1;
                        cz7Var.setSelection(Math.min(selectionStart2, cz7Var.length()));
                    }
                    dz7Var.I1.invalidate();
                    dz7Var.x1 = false;
                    dz7Var.H0();
                    break;
                }
                break;
            case 3:
                rg8 rg8Var = (rg8) obj;
                if (!rg8Var.e1) {
                    gs5 gs5Var = (gs5) rg8Var.c0[2];
                    int selectionStart3 = gs5Var.getSelectionStart();
                    String obj5 = gs5Var.getText().toString();
                    if (this.b == 3) {
                        obj5 = obj5.substring(0, this.c).concat(obj5.substring(this.c + 1));
                        selectionStart3--;
                    }
                    StringBuilder sb3 = new StringBuilder(obj5.length());
                    int i21 = 0;
                    while (i21 < obj5.length()) {
                        int i22 = i21 + 1;
                        String substring3 = obj5.substring(i21, i22);
                        if ("0123456789".contains(substring3)) {
                            sb3.append(substring3);
                        }
                        i21 = i22;
                    }
                    rg8Var.e1 = true;
                    String hintText3 = gs5Var.getHintText();
                    if (hintText3 != null) {
                        int i23 = 0;
                        while (true) {
                            if (i23 < sb3.length()) {
                                if (i23 < hintText3.length()) {
                                    if (hintText3.charAt(i23) == ' ') {
                                        sb3.insert(i23, ' ');
                                        i23++;
                                        if (selectionStart3 == i23 && (i6 = this.b) != 2 && i6 != 3) {
                                            selectionStart3++;
                                        }
                                    }
                                    i23++;
                                } else {
                                    sb3.insert(i23, ' ');
                                    if (selectionStart3 == i23 + 1 && (i5 = this.b) != 2 && i5 != 3) {
                                        selectionStart3++;
                                    }
                                }
                            }
                        }
                    }
                    gs5Var.setText(sb3);
                    if (selectionStart3 >= 0) {
                        gs5Var.setSelection(Math.min(selectionStart3, gs5Var.length()));
                    }
                    gs5Var.invalidate();
                    rg8Var.e1 = false;
                    break;
                }
                break;
            default:
                p pVar = (p) obj;
                if (!pVar.r0) {
                    gs5 gs5Var2 = (gs5) pVar.f[9];
                    int selectionStart4 = gs5Var2.getSelectionStart();
                    String obj6 = gs5Var2.getText().toString();
                    if (this.b == 3) {
                        obj6 = obj6.substring(0, this.c).concat(obj6.substring(this.c + 1));
                        selectionStart4--;
                    }
                    StringBuilder sb4 = new StringBuilder(obj6.length());
                    int i24 = 0;
                    while (i24 < obj6.length()) {
                        int i25 = i24 + 1;
                        String substring4 = obj6.substring(i24, i25);
                        if ("0123456789".contains(substring4)) {
                            sb4.append(substring4);
                        }
                        i24 = i25;
                    }
                    pVar.r0 = true;
                    String hintText4 = gs5Var2.getHintText();
                    if (hintText4 != null) {
                        int i26 = 0;
                        while (true) {
                            if (i26 < sb4.length()) {
                                if (i26 < hintText4.length()) {
                                    if (hintText4.charAt(i26) == ' ') {
                                        sb4.insert(i26, ' ');
                                        i26++;
                                        if (selectionStart4 == i26 && (i8 = this.b) != 2 && i8 != 3) {
                                            selectionStart4++;
                                        }
                                    }
                                    i26++;
                                } else {
                                    sb4.insert(i26, ' ');
                                    if (selectionStart4 == i26 + 1 && (i7 = this.b) != 2 && i7 != 3) {
                                        selectionStart4++;
                                    }
                                }
                            }
                        }
                    }
                    gs5Var2.setText(sb4);
                    if (selectionStart4 >= 0) {
                        gs5Var2.setSelection(Math.min(selectionStart4, gs5Var2.length()));
                    }
                    gs5Var2.invalidate();
                    pVar.r0 = false;
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (i2 != 0 || i3 != 1) {
                    if (i2 != 1 || i3 != 0) {
                        this.b = -1;
                        break;
                    } else if (charSequence.charAt(i) == ' ' && i > 0) {
                        this.b = 3;
                        this.c = i - 1;
                        break;
                    } else {
                        this.b = 2;
                        break;
                    }
                } else {
                    this.b = 1;
                    break;
                }
            case 2:
                if (i2 != 0 || i3 != 1) {
                    if (i2 != 1 || i3 != 0) {
                        this.b = -1;
                        break;
                    } else if (charSequence.charAt(i) == ' ' && i > 0) {
                        this.b = 3;
                        this.c = i - 1;
                        break;
                    } else {
                        this.b = 2;
                        break;
                    }
                } else {
                    this.b = 1;
                    break;
                }
            case 3:
                if (i2 != 0 || i3 != 1) {
                    if (i2 != 1 || i3 != 0) {
                        this.b = -1;
                        break;
                    } else if (charSequence.charAt(i) == ' ' && i > 0) {
                        this.b = 3;
                        this.c = i - 1;
                        break;
                    } else {
                        this.b = 2;
                        break;
                    }
                } else {
                    this.b = 1;
                    break;
                }
            default:
                if (i2 != 0 || i3 != 1) {
                    if (i2 != 1 || i3 != 0) {
                        this.b = -1;
                        break;
                    } else if (charSequence.charAt(i) == ' ' && i > 0) {
                        this.b = 3;
                        this.c = i - 1;
                        break;
                    } else {
                        this.b = 2;
                        break;
                    }
                } else {
                    this.b = 1;
                    break;
                }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    public /* synthetic */ ho2(Object obj, byte b) {
        this.a = b;
        this.d = obj;
        this.b = -1;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }
}
