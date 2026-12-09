package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class SymbolNotFoundException extends JMathTeXException {
    private static final long serialVersionUID = -3005021333407670912L;

    public SymbolNotFoundException(String str) {
        super(bh4.y("There's no symbol with the name '", str, "' defined in 'TeXSymbols.xml'!"));
    }
}
