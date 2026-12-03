package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class SymbolNotFoundException extends JMathTeXException {
    private static final long serialVersionUID = -3005021333407670912L;

    public SymbolNotFoundException(String str) {
        super(ig4.y("There's no symbol with the name '", str, "' defined in 'TeXSymbols.xml'!"));
    }
}
